package uk.ac.tees.mad.s3654526.ui.saved

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import uk.ac.tees.mad.s3654526.R

fun showFingerprint(
    activity: FragmentActivity,
    onOk: () -> Unit,
    onError: (String) -> Unit
) {
    val manager = BiometricManager.from(activity)
    val canAuth = manager.canAuthenticate(
        BiometricManager.Authenticators.BIOMETRIC_STRONG or
            BiometricManager.Authenticators.DEVICE_CREDENTIAL
    )
    if (canAuth != BiometricManager.BIOMETRIC_SUCCESS) {
        onError(activity.getString(R.string.saved_no_lock))
        return
    }

    val info = BiometricPrompt.PromptInfo.Builder()
        .setTitle(activity.getString(R.string.saved_unlock_title))
        .setSubtitle(activity.getString(R.string.saved_unlock_subtitle))
        .setAllowedAuthenticators(
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
                BiometricManager.Authenticators.DEVICE_CREDENTIAL
        )
        .build()

    val prompt = BiometricPrompt(
        activity,
        ContextCompat.getMainExecutor(activity),
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                onOk()
            }

            override fun onAuthenticationError(code: Int, msg: CharSequence) {
                onError(msg.toString())
            }
        }
    )
    prompt.authenticate(info)
}
