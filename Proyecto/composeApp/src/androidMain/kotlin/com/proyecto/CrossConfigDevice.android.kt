package com.proyecto

import android.content.Context
import android.content.res.Configuration
import com.proyecto.data.CrossConfigDevice

class CrossConfigDevice(private val context: Context) : CrossConfigDevice {
    override fun isDarkModeEnabled(): Boolean {
        return (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
    }
}
