package com.snv.tradematrix.feature_login.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel

@Composable()
fun LoginScreen(
    onNavigateToDashboard: () -> Unit
) {
    Text("Welcome Login Screen")
}