package com.proyecto

import androidx.compose.runtime.Composable
import com.proyecto.data.DatabaseDriverFactory
import com.proyecto.db.Database

@Composable
actual fun createAppDatabase(): Database {
    val databaseDriverFactory = DatabaseDriverFactory()
    val driver = databaseDriverFactory.createDriver()
    return Database(driver)
}
