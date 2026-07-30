package com.snv.tradematrix.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.snv.tradematrix.feature_login.data.local.UserSessionDao
import com.snv.tradematrix.feature_login.data.local.UserSessionEntity

@Database(
    entities = [UserSessionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TradeMatrixDatabase : RoomDatabase(){
    abstract fun userSessionDao(): UserSessionDao
}