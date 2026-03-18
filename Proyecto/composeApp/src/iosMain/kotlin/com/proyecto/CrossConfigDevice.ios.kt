package com.proyecto

import platform.UIKit.UIScreen
import platform.UIKit.UIUserInterfaceStyle
import com.proyecto.data.CrossConfigDevice

class CrossConfigDevice : CrossConfigDevice {
    override fun isDarkModeEnabled(): Boolean {
        val traitCollection = UIScreen.mainScreen.traitCollection
        return traitCollection.userInterfaceStyle == UIUserInterfaceStyle.UIUserInterfaceStyleDark
    }
}
