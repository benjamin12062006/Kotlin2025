package com.proyecto

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.proyecto.data.CrossConfigDevice
import com.proyecto.data.SessionCache
import com.proyecto.data.TitleTopBarTypes
import com.proyecto.db.Database

import com.proyecto.navigation.AppNavigator
import com.proyecto.navigation.Navigation
import com.proyecto.navigation.Screen

@Composable
expect fun createAppDatabase(): Database

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(configDevice: CrossConfigDevice? = null) {
    SessionCache.configDevice = configDevice
    AppTheme {
        val navigator = remember { AppNavigator() }
        val appDatabase = createAppDatabase()
        val titleTopBar = getTitleTopBar(navigator.currentScreen)
        val isEditOrAddExpenses = navigator.currentScreen != Screen.HOME
        val colors = getColorsTheme()

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.colorBackground),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = titleTopBar,
                            fontSize = 25.sp,
                            color = colors.textColor
                        )
                    },
                    navigationIcon = {
                        if (isEditOrAddExpenses) {
                            IconButton(
                                onClick = {
                                    navigator.navigateBack()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    tint = colors.textColor,
                                    contentDescription = "Back arrow Icon"
                                )
                            }
                        } else {
                            Icon(
                                imageVector = Icons.Default.Apps,
                                tint = colors.textColor,
                                contentDescription = "Dashboard Icon"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colors.colorBackground,
                        titleContentColor = colors.textColor,
                        navigationIconContentColor = colors.textColor
                    )
                )
            },
            floatingActionButton = {
                if (!isEditOrAddExpenses) {
                    FloatingActionButton(
                        onClick = {
                            navigator.navigateToAddExpense()
                        },
                        shape = RoundedCornerShape(16.dp),
                        containerColor = colors.purple,
                        contentColor = Color.White,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            tint = Color.White,
                            contentDescription = "Floating icon"
                        )
                    }
                }
            },
            containerColor = colors.colorBackground
        ) { paddingValues ->
            Navigation(
                paddingValues = paddingValues,
                navigator = navigator,
                appDatabase = appDatabase
            )
        }
    }
}


@Composable
fun getTitleTopBar(currentScreen: Screen): String {
    return when (currentScreen) {
        Screen.HOME -> TitleTopBarTypes.DASHBOARD.value
        Screen.ADD_EXPENSE -> TitleTopBarTypes.ADD_EXPENSE.value
        Screen.EDIT_EXPENSE -> TitleTopBarTypes.EDIT_EXPENSE.value
    }
}