package com.ashutosh.myexpense.ui.screen.display.shop

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ashutosh.myexpense.data.view.Item
import com.ashutosh.myexpense.domain.data.data.TransactionSpentChartData
import com.ashutosh.myexpense.domain.data.emptyImmutableList
import com.ashutosh.myexpense.domain.data.interfaces.ChartSource
import com.ashutosh.myexpense.domain.data.interfaces.avg
import com.ashutosh.myexpense.domain.data.interfaces.median
import com.ashutosh.myexpense.domain.data.interfaces.runMovingAverageChartDataTransaction
import com.ashutosh.myexpense.domain.data.interfaces.runMovingMedianChartDataTransaction
import com.ashutosh.myexpense.domain.data.interfaces.runMovingTotalChartDataTransaction
import com.ashutosh.myexpense.domain.usecase.data.GetItemsForShopUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetShopEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByDayForShopUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByMonthForShopUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByWeekForShopUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByYearForShopUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentForShopUseCase
import com.ashutosh.myexpense.ui.component.SpendingSummaryPeriod
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Immutable
data class DisplayShopUiState(
    val listState: LazyListState = LazyListState(),
    val chartEntryModelProducer: CartesianChartModelProducer = CartesianChartModelProducer(),
    val spentByTime: ImmutableList<ChartSource> = emptyImmutableList(),
    val spentByTimePeriod: SpendingSummaryPeriod = SpendingSummaryPeriod.Month,
    val shopName: String = String(),
    val items: Flow<PagingData<Item>> = emptyFlow(),
    val totalChartEntryModelProducer: CartesianChartModelProducer = CartesianChartModelProducer(),
    val totalSpentValue: Float = 0f,
    val averageChartEntryModelProducer: CartesianChartModelProducer = CartesianChartModelProducer(),
    val averageSpentValue: Float = 0f,
    val medianChartEntryModelProducer: CartesianChartModelProducer = CartesianChartModelProducer(),
    val medianSpentValue: Float = 0f,
)

@Immutable
sealed class DisplayShopEvent {
    data object NavigateBack : DisplayShopEvent()

    data class NavigateDisplayProduct(val productId: Long) : DisplayShopEvent()

    data class NavigateDisplayProductCategory(val productCategoryId: Long) : DisplayShopEvent()

    data class NavigateEditProductCategory(val productCategoryId: Long) : DisplayShopEvent()

    data class NavigateDisplayProductProducer(val productProducerId: Long) : DisplayShopEvent()

    data class NavigateEditProductProducer(val productProducerId: Long) : DisplayShopEvent()

    data class NavigateEditItem(val itemId: Long) : DisplayShopEvent()

    data object NavigateEditShop : DisplayShopEvent()

    data class SetSpentByTimePeriod(val newPeriod: SpendingSummaryPeriod) : DisplayShopEvent()
}

@HiltViewModel
class DisplayShopViewModel
@Inject
constructor(
    private val getShopEntityUseCase: GetShopEntityUseCase,
    private val getItemsForShopUseCase: GetItemsForShopUseCase,
    private val getTotalSpentForShopUseCase: GetTotalSpentForShopUseCase,
    private val getTotalSpentByDayForShopUseCase: GetTotalSpentByDayForShopUseCase,
    private val getTotalSpentByWeekForShopUseCase: GetTotalSpentByWeekForShopUseCase,
    private val getTotalSpentByMonthForShopUseCase: GetTotalSpentByMonthForShopUseCase,
    private val getTotalSpentByYearForShopUseCase: GetTotalSpentByYearForShopUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(DisplayShopUiState())
    val uiState = _uiState.asStateFlow()

    private var job: Job? = null
    private var chartJob: Job? = null

    private var _shopId: Long? = null

    suspend fun checkExists(id: Long?) =
        viewModelScope
            .async {
                return@async id?.let { getShopEntityUseCase(it).first() } != null
            }
            .await()

    fun updateState(shopId: Long?) =
        viewModelScope.launch {
            if (shopId == null || _shopId == shopId) return@launch
            val shop = getShopEntityUseCase(shopId).first() ?: return@launch
            _shopId = shop.id

            job?.cancel()
            job =
                viewModelScope.launch {
                    viewModelScope.launch {
                        _uiState.update { currentState ->
                            currentState.copy(
                                shopName = shop.name,
                                items = getItemsForShopUseCase(shopId).cachedIn(this),
                            )
                        }
                    }

                    viewModelScope.launch {
                        getTotalSpentForShopUseCase(shopId).collectLatest {
                            _uiState.update { currentState ->
                                currentState.copy(totalSpentValue = it ?: 0f)
                            }
                        }
                    }
                }

            updateChartJob(_uiState.value.spentByTimePeriod, shopId)
        }

    fun handleEvent(event: DisplayShopEvent) {
        when (event) {
            is DisplayShopEvent.NavigateBack -> {}
            is DisplayShopEvent.NavigateDisplayProduct -> {}
            is DisplayShopEvent.NavigateDisplayProductCategory -> {}
            is DisplayShopEvent.NavigateEditProductCategory -> {}
            is DisplayShopEvent.NavigateDisplayProductProducer -> {}
            is DisplayShopEvent.NavigateEditProductProducer -> {}
            is DisplayShopEvent.NavigateEditItem -> {}
            is DisplayShopEvent.NavigateEditShop -> {}
            is DisplayShopEvent.SetSpentByTimePeriod -> setSpentByTimePeriod((event.newPeriod))
        }
    }

    private fun setSpentByTimePeriod(newPeriod: SpendingSummaryPeriod) {
        _uiState.update { currentState -> currentState.copy(spentByTimePeriod = newPeriod) }

        _shopId?.let { updateChartJob(newPeriod, it) }
    }

    private fun updateChartJob(period: SpendingSummaryPeriod, productId: Long) {
        chartJob?.cancel()
        chartJob =
            viewModelScope.launch {
                when (period) {
                    SpendingSummaryPeriod.Day -> {
                        getTotalSpentByDayForShopUseCase(productId).collectLatest {
                            updateChartUiState(it)
                        }
                    }

                    SpendingSummaryPeriod.Week -> {
                        getTotalSpentByWeekForShopUseCase(productId).collectLatest {
                            updateChartUiState(it)
                        }
                    }

                    SpendingSummaryPeriod.Month -> {
                        getTotalSpentByMonthForShopUseCase(productId).collectLatest {
                            updateChartUiState(it)
                        }
                    }

                    SpendingSummaryPeriod.Year -> {
                        getTotalSpentByYearForShopUseCase(productId).collectLatest {
                            updateChartUiState(it)
                        }
                    }
                }
            }
    }

    private suspend fun updateChartUiState(spentByTime: ImmutableList<TransactionSpentChartData>) {
        withContext(Dispatchers.Default) {
            _uiState.update { currentState ->
                currentState.copy(
                    spentByTime = spentByTime,
                    averageSpentValue = spentByTime.avg(),
                    medianSpentValue = spentByTime.median(),
                )
            }

            val currentUiState = _uiState.value
            currentUiState.totalChartEntryModelProducer.runMovingTotalChartDataTransaction(spentByTime)
            currentUiState.averageChartEntryModelProducer.runMovingAverageChartDataTransaction(
                spentByTime
            )
            currentUiState.medianChartEntryModelProducer.runMovingMedianChartDataTransaction(
                spentByTime
            )
        }
    }
}
