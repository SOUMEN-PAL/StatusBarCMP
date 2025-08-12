package org.zynetic.statusbarcheck
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.activity.ComponentActivity

fun ComponentActivity.setStatusBarLightIcons(light: Boolean) {
    val window = window
    WindowCompat.setDecorFitsSystemWindows(window, false)
    WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = light
}

actual fun setStatusBarLightIcons(light: Boolean) {
    val activity = CurrentActivityHolder.activity ?: return
    val window = activity.window
    WindowCompat.setDecorFitsSystemWindows(window, false)
    WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = light
}