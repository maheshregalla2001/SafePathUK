package uk.ac.tees.mad.sxxxxxxxx.ui.saved

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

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
        onError("Fingerprint or screen lock is not set up on this device")
        return
    }

    val info = BiometricPrompt.PromptInfo.Builder()
        .setTitle("Unlock Saved places")
        .setSubtitle("Use your fingerprint or device PIN")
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
