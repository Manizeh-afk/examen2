package com.manizeh.mercado.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ProductEntity::class, PostEntity::class, ExchangeRateEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun postDao(): PostDao
    abstract fun exchangeRateDao(): ExchangeRateDao
}
