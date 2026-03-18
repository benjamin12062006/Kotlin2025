package com.proyecto.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.proyecto.data.ExpenseRepoImpl
import com.proyecto.db.Database
import com.proyecto.getColorsTheme
import com.proyecto.network.createHttpClient
import com.proyecto.presentacion.ExpensesUiState
import com.proyecto.presentacion.ExpensesViewModel
import com.proyecto.ui.EditExpenseScreenPlaceholder
import com.proyecto.ui.ExpensesScreen

// Enum para las pantallas
enum class Screen {
    HOME,
    ADD_EXPENSE,
    EDIT_EXPENSE
}

// Clase para manejar el estado de navegación
class AppNavigator {
    var currentScreen by mutableStateOf(Screen.HOME)
        private set

    var selectedExpenseId by mutableStateOf(0L)
        private set

    fun navigateToHome() {
        currentScreen = Screen.HOME
        selectedExpenseId = 0L
    }

    fun navigateToAddExpense() {
        currentScreen = Screen.ADD_EXPENSE
        selectedExpenseId = 0L
    }

    fun navigateToEditExpense(expenseId: Long) {
        currentScreen = Screen.EDIT_EXPENSE
        selectedExpenseId = expenseId
    }

    fun navigateBack() {
        when (currentScreen) {
            Screen.ADD_EXPENSE, Screen.EDIT_EXPENSE -> navigateToHome()
            Screen.HOME -> { /* Ya estamos en home */ }
        }
    }
}

@Composable
fun Navigation(
    paddingValues: PaddingValues = PaddingValues(),
    navigator: AppNavigator = remember { AppNavigator() },
    appDatabase: Database
) {
    val colors = getColorsTheme()
    val httpClient = remember { createHttpClient() }
    val viewModel: ExpensesViewModel = viewModel { ExpensesViewModel(ExpenseRepoImpl(appDatabase, httpClient)) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AnimatedContent(targetState = navigator.currentScreen) { screen ->
        when (screen) {
            Screen.HOME -> {
                ExpensesScreen(
                    uiState = uiState,
                    onExpenseClick = { expense ->
                        navigator.navigateToEditExpense(expense.id)
                    },
                    modifier = Modifier
                        .background(colors.colorBackground)
                        .padding(paddingValues),
                    onDeleteExpense = {expenseToDelete ->
                        viewModel.deleteExpense(expenseToDelete.id)

                    }
                )
            }

            Screen.ADD_EXPENSE -> {
                EditExpenseScreenPlaceholder(
                    expeseToEdit = null,
                    categoryList = viewModel.getCategorues(),
                    onSaveExpense = { expense ->
                        viewModel.addExpense(expense)
                        navigator.navigateBack()
                    },
                    navigator = navigator,
                    modifier = Modifier
                        .background(colors.colorBackground)
                        .padding(paddingValues)
                )
            }

            Screen.EDIT_EXPENSE -> {
                // Ahora manejamos correctamente la sealed class
                when (val currentState = uiState) {
                    is ExpensesUiState.Success -> {
                        val expense = currentState.expenses.find { it.id == navigator.selectedExpenseId }
                        if (expense != null) {
                            EditExpenseScreenPlaceholder(
                                expeseToEdit = expense,
                                categoryList = viewModel.getCategorues(),
                                onSaveExpense = { updatedExpense ->
                                    viewModel.editExpense(updatedExpense)
                                    navigator.navigateBack()
                                },
                                navigator = navigator,
                                modifier = Modifier
                                    .background(colors.colorBackground)
                                    .padding(paddingValues)
                            )
                        } else {
                            Text("Gasto no encontrado")
                        }
                    }
                    else -> {
                        Text("Cargando...")
                    }
                }
            }
        }
    }
}
