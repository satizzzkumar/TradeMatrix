package com.snv.tradematrix.feature_login.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserSessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserSession(session: UserSessionEntity)

    @Query("SELECT * FROM user_session WHERE id = 1")
    fun getUserSession(): Flow<UserSessionEntity?>

    @Query("DELETE FROM user_session WHERE id = 1")
    suspend fun clearSession()
}