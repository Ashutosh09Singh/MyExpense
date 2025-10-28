package com.ashutosh.myexpense.ui.screen.modify.productcategory.addproductcategory

import com.ashutosh.myexpense.domain.data.FieldError
import com.ashutosh.myexpense.domain.usecase.data.GetAllProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertProductCategoryEntityUseCaseResult
import com.ashutosh.myexpense.ui.screen.modify.productcategory.ModifyProductCategoryEvent
import com.ashutosh.myexpense.ui.screen.modify.productcategory.ModifyProductCategoryEventResult
import com.ashutosh.myexpense.ui.screen.modify.productcategory.ModifyProductCategoryViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.update

@HiltViewModel
class AddProductCategoryViewModel
@Inject
constructor(
    private val insertProductCategoryEntityUseCase: InsertProductCategoryEntityUseCase,
    override val getAllProductCategoryEntityUseCase: GetAllProductCategoryEntityUseCase,
) : ModifyProductCategoryViewModel() {

    init {
        init()
    }

    override suspend fun handleEvent(
        event: ModifyProductCategoryEvent
    ): ModifyProductCategoryEventResult {
        return when (event) {
            is ModifyProductCategoryEvent.Submit -> {
                val state = uiState.value
                val result = insertProductCategoryEntityUseCase(name = state.name.data)

                when (result) {
                    is InsertProductCategoryEntityUseCaseResult.Error -> {
                        result.errors.forEach {
                            when (it) {
                                InsertProductCategoryEntityUseCaseResult.NameDuplicateValue -> {
                                    _uiState.update { currenState ->
                                        currenState.copy(
                                            name =
                                                currenState.name.toError(
                                                    FieldError.DuplicateValueError
                                                )
                                        )
                                    }
                                }
                                InsertProductCategoryEntityUseCaseResult.NameNoValue -> {
                                    _uiState.update { currenState ->
                                        currenState.copy(
                                            name = currenState.name.toError(FieldError.NoValueError)
                                        )
                                    }
                                }
                            }
                        }

                        ModifyProductCategoryEventResult.Failure
                    }
                    is InsertProductCategoryEntityUseCaseResult.Success -> {
                        ModifyProductCategoryEventResult.SuccessInsert(result.id)
                    }
                }
            }
            else -> super.handleEvent(event)
        }
    }
}
