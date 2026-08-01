package com.snv.tradematrix.feature_login.data

import android.content.Context
import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import javax.inject.Inject

class KiteAuthUiProvider @Inject constructor() {

    fun openLogin(
        context: Context,
        loginUrl: String
    ) {
        CustomTabsIntent.Builder()
            .setShowTitle(true)
            .build()
            .launchUrl(context, Uri.parse(loginUrl))
    }
}