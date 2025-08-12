package org.zynetic.statusbarcheck

import platform.UIKit.*
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue

actual fun setStatusBarLightIcons(light: Boolean) {
    dispatch_async(dispatch_get_main_queue()) {
        val style: UIStatusBarStyle =
            if (light) UIStatusBarStyleDarkContent else UIStatusBarStyleLightContent
        // Requires Info.plist: UIViewControllerBasedStatusBarAppearance = false
        UIApplication.sharedApplication.setStatusBarStyle(style, animated = true)
    }
}
