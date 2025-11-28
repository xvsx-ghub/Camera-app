package com.wiswm.cameraapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.ui.tooling.preview.Preview
import cameraapp.composeapp.generated.resources.Res
import cameraapp.composeapp.generated.resources.ic_back
import cameraapp.composeapp.generated.resources.ic_capture
import cameraapp.composeapp.generated.resources.ic_confirm
import cameraapp.composeapp.generated.resources.ic_photo
import com.wiswm.camera.CameraScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                CameraScreen("", { taskTag, photoPath ->
                    showContent = false
                }).Content(
                    iconBack = Res.drawable.ic_back,
                    iconCapture = Res.drawable.ic_capture,
                    iconPhoto = Res.drawable.ic_photo,
                    iconConfirm = Res.drawable.ic_confirm
                )
            }
        }
    }
}