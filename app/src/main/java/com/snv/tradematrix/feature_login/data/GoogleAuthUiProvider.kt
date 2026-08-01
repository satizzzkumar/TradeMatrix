package com.snv.tradematrix.feature_login.data

import android.app.Activity
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.snv.tradematrix.R
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class GoogleAuthUiProvider @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {
    suspend fun signIn(activity: Activity): Result<String?> {
        return try {
            val credentialManager = CredentialManager.create(activity)

            val googleIdOption = GetGoogleIdOption.Builder()
                .setServerClientId(activity.getString(R.string.web_client_id))
                .setFilterByAuthorizedAccounts(false)
                .setAutoSelectEnabled(false)
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = credentialManager.getCredential(
                context = activity,
                request = request
            )

            val credential = result.credential
            if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                val googleIdTokenCredential =
                    GoogleIdTokenCredential.createFrom(credential.data)

                val firebaseCredential = GoogleAuthProvider.getCredential(
                    googleIdTokenCredential.idToken,
                    null
                )

                val authResult = firebaseAuth.signInWithCredential(firebaseCredential).await()
                Result.success(authResult.user?.email)
            } else {
                Result.failure(IllegalStateException("Invalid Google credential"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}