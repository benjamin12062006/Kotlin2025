package com.proyecto

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.proyecto.data.DatabaseDriverFactory
import com.proyecto.db.Database

@Composable
actual fun createAppDatabase(): Database {
    val context = LocalContext.current
    val databaseDriverFactory = DatabaseDriverFactory(context)
    val driver = databaseDriverFactory.createDriver()
    return Database(driver)
}
