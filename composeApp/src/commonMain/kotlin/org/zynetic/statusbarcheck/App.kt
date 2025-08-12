package org.zynetic.statusbarcheck

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import statusbarcheck.composeapp.generated.resources.Res
import statusbarcheck.composeapp.generated.resources.compose_multiplatform

/**
 *
 * In Jetpack Compose, DisposableEffect is a side-effect API that lets you run some code when a
 * Composable enters the composition and then clean it up when it leaves the composition.
 */
@Composable
@Preview
fun App() {
    DisposableEffect(Unit){
        setStatusBarLightIcons(true)

        onDispose {
            setStatusBarLightIcons(false)
        }
    }
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(Color(0xFFBDD5EA))
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = {
                showContent = !showContent
                setStatusBarLightIcons(showContent)

            }) {
                Text("Click me!")
            }

        }
    }
}