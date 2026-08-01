package com.snv.tradematrix.core.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.snv.tradematrix.feature_dashboard.presentation.DashboardScreen
import com.snv.tradematrix.feature_login.data.KiteAuthUiProvider
import com.snv.tradematrix.feature_login.presentation.LoginScreen
import com.snv.tradematrix.feature_login.presentation.LoginViewModel
import com.snv.tradematrix.feature_splash.presentation.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    callbackUri: Uri?,
    onCallbackConsumed: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToDashboard = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.LOGIN) { backStackEntry ->
            val viewModel: LoginViewModel = hiltViewModel(backStackEntry)
            val kiteAuthUiProvider = KiteAuthUiProvider()

            LaunchedEffect(callbackUri) {
                callbackUri?.let { uri ->
                    val requestToken = uri.getQueryParameter("request_token")
                    val status = uri.getQueryParameter("status")

                    viewModel.onKiteCallbackReceived(
                        requestToken = requestToken,
                        status = status
                    )
                    onCallbackConsumed()
                }
            }

            LoginScreen(
                onNavigateToDashboard = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                kiteAuthUiProvider = kiteAuthUiProvider,
                viewModel = viewModel
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.DASHBOARD) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}