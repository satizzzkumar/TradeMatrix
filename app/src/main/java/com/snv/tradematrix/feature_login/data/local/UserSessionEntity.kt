package com.snv.tradematrix.feature_login.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_session")
data class UserSessionEntity (
    @PrimaryKey val id: Int = 1,
    val email: String,
    val isLoggedIn: Boolean
)