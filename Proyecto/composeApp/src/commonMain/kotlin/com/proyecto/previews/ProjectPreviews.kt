package com.proyecto.previews

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.proyecto.data.ExpenseManager
import com.proyecto.model.Expense
import com.proyecto.model.ExpenseCategory
import com.proyecto.presentacion.ExpensesUiState
import com.proyecto.ui.AllExpensesHeader
import com.proyecto.ui.ExpenseItem
import com.proyecto.ui.ExpensesScreen
import com.proyecto.ui.ExpensessTotalHeader
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun ProjectPreviews() {
    Surface(color = Color.White) {
        Box(modifier = Modifier.padding(16.dp)) {
            ExpensessTotalHeader(total = 1234.56)
        }
    }
}

@Preview
@Composable
fun AllExpensesScreenPreview() {
    Surface(color = Color.White) {
        Box(modifier = Modifier.padding(16.dp)) {
            AllExpensesHeader()
        }
    }
}


@Preview
@Composable
fun ExpensItemPReview() {
    Surface(color = Color.White) {
        Box(modifier = Modifier.padding(16.dp)) {
            ExpenseItem(
                expense = ExpenseManager.fakeExpense[0],
                onExpenseClick = {}
            )
        }
    }
}


@Preview()
@Composable
fun ExpensesScreenPreview() {
    Surface(color = Color.White) {
        ExpensesScreen(
            uiState = ExpensesUiState.Success(
                expenses = ExpenseManager.fakeExpense,
                total = 1052.2
            ), onExpenseClick = {}, onDeleteExpense = {})
    }
}