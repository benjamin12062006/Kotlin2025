package com.proyecto.data
import androidx.compose.runtime.mutableStateListOf
import com.proyecto.model.Expense
import com.proyecto.model.ExpenseCategory

object ExpenseManager {
    private var currendId = 1L

    val fakeExpense = mutableStateListOf(
        Expense(
            id = currendId++,
            amount = 120.0,
            category = ExpenseCategory.GROCERIES,
            description = "Supermercado"
        ),
        Expense(
            id = currendId++,
            amount = 45.0,
            category = ExpenseCategory.SNACKS,
            description = "Snacks y dulces"
        ),
        Expense(
            id = currendId++,
            amount = 60.0,
            category = ExpenseCategory.CAR,
            description = "Gasolina"
        ),
        Expense(
            id = currendId++,
            amount = 90.0,
            category = ExpenseCategory.PARTY,
            description = "Fiesta"
        ),
        Expense(
            id = currendId++,
            amount = 15.0,
            category = ExpenseCategory.COFFEE,
            description = "Café"
        ),
        Expense(
            id = currendId++,
            amount = 200.0,
            category = ExpenseCategory.HOUSE,
            description = "Renta"
        ), Expense(
            id = currendId++,
            amount = 70.0,
            category = ExpenseCategory.OTHER,
            description = "Servicios"
        )

    )


    fun addExpense(expense: Expense){
        fakeExpense.add(expense.copy(id = currendId++))
    }

    fun editExpense(expense: Expense){
        val index = fakeExpense.indexOfFirst {
            it.id == expense.id
        }
        if (index != -1) {
            fakeExpense[index] = fakeExpense[index].copy(
                amount = expense.amount,
                category = expense.category,
                description = expense.description
            )
        }
    }

    fun deleteExpense(expense: Expense){
        val index = fakeExpense.indexOfFirst {
            it.id == expense.id
        }
        fakeExpense.removeAt(index)
    }


    fun getCategories(): List<ExpenseCategory> {
        return listOf(
            ExpenseCategory.GROCERIES,
            ExpenseCategory.PARTY,
            ExpenseCategory.SNACKS,
            ExpenseCategory.COFFEE,
            ExpenseCategory.CAR,
            ExpenseCategory.HOUSE,
            ExpenseCategory.OTHER
        )
    }



}
