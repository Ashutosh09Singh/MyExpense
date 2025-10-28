package com.ashutosh.myexpense.domain.usecase

import android.content.Context
import android.net.Uri
import com.ashutosh.myexpense.data.database.exportDataAsCompactCsv
import com.ashutosh.myexpense.data.database.exportDataAsJson
import com.ashutosh.myexpense.data.database.exportDataAsRawCsv
import com.ashutosh.myexpense.data.preference.AppPreferences
import com.ashutosh.myexpense.data.preference.getExportType
import com.ashutosh.myexpense.data.repository.ExportRepositorySource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ExportDataUIBlockingUseCase(
    @param:ApplicationContext val appContext: Context,
    private val exportRepository: ExportRepositorySource,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
) {
    suspend operator fun invoke(
        uri: Uri,
        onMaxProgressChange: (newMaxProgress: Int) -> Unit,
        onProgressChange: (newProgress: Int) -> Unit,
        onFinished: () -> Unit,
    ) =
        withContext(dispatcher) {
            when (AppPreferences.getExportType(appContext).first()) {
                AppPreferences.Export.Type.Values.CompactCSV -> {
                    exportDataAsCompactCsv(
                        appContext,
                        uri,
                        exportRepository,
                        onMaxProgressChange,
                        onProgressChange,
                        onFinished,
                    )
                }

                AppPreferences.Export.Type.Values.RawCSV -> {
                    exportDataAsRawCsv(
                        appContext,
                        uri,
                        exportRepository,
                        onMaxProgressChange,
                        onProgressChange,
                        onFinished,
                    )
                }

                AppPreferences.Export.Type.Values.JSON -> {
                    exportDataAsJson(
                        appContext,
                        uri,
                        exportRepository,
                        onMaxProgressChange,
                        onProgressChange,
                        onFinished,
                    )
                }
            }
        }
}
