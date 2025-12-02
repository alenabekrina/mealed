package com.alenabekrina.mealed.login

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import mealed.composeapp.generated.resources.Res
import mealed.composeapp.generated.resources.log_in_with_google
import org.jetbrains.compose.resources.stringResource

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
) {
    Button(
        onClick = { viewModel.onLogInWithGoogleClicked() },
    ) {
        Text(
            text = stringResource(Res.string.log_in_with_google)
        )
    }
}