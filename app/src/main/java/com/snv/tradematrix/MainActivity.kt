package com.snv.tradematrix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.snv.tradematrix.core.navigation.AppNavGraph
import com.snv.tradematrix.feature_login.presentation.LoginScreen
import com.snv.tradematrix.ui.theme.TradeMatrixTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TradeMatrixTheme {
                AppNavGraph()
            }
        }
    }
}



