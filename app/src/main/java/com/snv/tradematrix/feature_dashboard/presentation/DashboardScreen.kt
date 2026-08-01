package com.snv.tradematrix.feature_dashboard.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.snv.tradematrix.feature_login.domain.model.LoginType

@Composable
fun DashboardScreen(
    onLogout: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val userSession by viewModel.userSession.collectAsStateWithLifecycle()

    val welcomeText = when (userSession?.loginType) {
        LoginType.KITE -> "Welcome to TradeMatrix - Kite Mode"
        LoginType.GOOGLE_MANUAL -> "Welcome ${userSession?.email.orEmpty()} - Manual Mode"
        null -> "Welcome to TradeMatrix"
    }

    val detailText = when (userSession?.loginType) {
        LoginType.KITE -> "Broker-linked trading data will be shown here."
        LoginType.GOOGLE_MANUAL -> "Manual trade entry and statistics will be shown here."
        null -> "Preparing your dashboard..."
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = welcomeText)
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = detailText)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                viewModel.logout()
                onLogout()
            }
        ) {
            Text(text = "Logout")
        }
    }
}