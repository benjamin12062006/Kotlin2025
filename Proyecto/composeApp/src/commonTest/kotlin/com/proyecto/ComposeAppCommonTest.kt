package com.proyecto

import com.proyecto.model.Expense
import com.proyecto.model.ExpenseCategory
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class ComposeAppCommonTest {

    @Test
    fun expense_model_list_test() {
        val expenseList = mutableListOf<Expense>()
        val expense = Expense(id = 1, amount = 100.0, category = ExpenseCategory.CAR, description = "Lunch")

//        When
        expenseList.add(expense);

//        Then
        assertContains(expenseList, expense)
    }

    @Test
    fun expense_model_param_test_success(){
        val expenseList = mutableListOf<Expense>()
        val expense = Expense(id = 1, amount = 100.0, category = ExpenseCategory.CAR, description = "Dinner")
        val expense2 = Expense(id = 2, amount = 50.0, category = ExpenseCategory.COFFEE, description = "Dinner")

//        When
        expenseList.add(expense)
        expenseList.add(expense2)

//        Then no son iguales

        assertNotEquals(expense.category, expense2.category)
        assertEquals(expenseList[0].description, expenseList[1].description)

    }
}