package com.ashutosh.myexpense.data.repository

import com.ashutosh.myexpense.data.dao.BackupDao

class BackupRepository(private val dao: BackupDao) : BackupRepositorySource {
    override suspend fun transactionCount(): Long = dao.transactionCount()

    override suspend fun transactionTotalSpent(): Long = dao.transactionTotalSpent()
}
