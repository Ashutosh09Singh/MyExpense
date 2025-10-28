package com.ashutosh.myexpense.data.repository

import com.ashutosh.myexpense.data.data.ItemEntity
import com.ashutosh.myexpense.data.data.ProductCategoryEntity
import com.ashutosh.myexpense.data.data.ProductEntity
import com.ashutosh.myexpense.data.data.ProductProducerEntity
import com.ashutosh.myexpense.data.data.ProductVariantEntity
import com.ashutosh.myexpense.data.data.ShopEntity
import com.ashutosh.myexpense.data.data.TransactionEntity

interface ImportRepositorySource {
    suspend fun insertAll(
        shopEntities: List<ShopEntity>,
        productProducerEntities: List<ProductProducerEntity>,
        productCategoryEntities: List<ProductCategoryEntity>,
        transactionEntities: List<TransactionEntity>,
        productEntities: List<ProductEntity>,
        productVariantEntities: List<ProductVariantEntity>,
        itemEntities: List<ItemEntity>,
    )
}
