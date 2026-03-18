package com.proyecto.domain

import com.proyecto.model.Expense
import com.proyecto.model.ExpenseCategory

interface ExpenseRepository {
    suspend fun getAllExpenses(): List<Expense>
    suspend fun addExpense(expense: Expense)
    suspend fun editExpense(expense: Expense)
    fun getCategories(): List<ExpenseCategory>
    suspend fun deleteExpense(id: Long)
}