package com.proyecto.presentacion

import androidx.compose.ui.input.pointer.PointerId
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.proyecto.domain.ExpenseRepository
import com.proyecto.model.Expense
import com.proyecto.model.ExpenseCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.exp



sealed class ExpensesUiState{
    object Loading : ExpensesUiState()
    data class Success(val expenses: List<Expense>, val total: Double): ExpensesUiState()
    data class Error(val message: String): ExpensesUiState()
}

class ExpensesViewModel(private  val repo: ExpenseRepository): ViewModel() {
    private  val  _uiState = MutableStateFlow<ExpensesUiState>(ExpensesUiState.Loading) // Estado inicial
    val uiState = _uiState.asStateFlow() // Cambio de asSharedFlow a asStateFlow para mejor compatibilidad

    init {
        getexpenseList()
    }
    private  fun getexpenseList(){
        viewModelScope.launch {
            try {
                val expenses = repo.getAllExpenses()
                _uiState.value = ExpensesUiState.Success(expenses, expenses.sumOf { it.amount })
            }catch (e: Exception){
                _uiState.value = ExpensesUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    private suspend  fun updateExpnseList(){
        viewModelScope.launch {
            try {
                val expenses = repo.getAllExpenses()
                _uiState.value = ExpensesUiState.Success(expenses, expenses.sumOf { it.amount })
            }catch (e: Exception){
                _uiState.value = ExpensesUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

     fun addExpense(expense: Expense){
         viewModelScope.launch {
             try {
                 repo.addExpense(expense)
                 updateExpnseList()

             }catch ( e: Exception){
                    _uiState.value = ExpensesUiState.Error(e.message ?: "Error desconocido")
             }
         }

    }
     fun editExpense(expense: Expense){
         viewModelScope.launch {
             try {
                 repo.editExpense(expense)
                 updateExpnseList()

             }catch ( e: Exception){
                 _uiState.value = ExpensesUiState.Error(e.message ?: "Error desconocido")
             }
         }
    }
    fun deleteExpense(id: Long){
        viewModelScope.launch {
            try {
                repo.deleteExpense(id)
                updateExpnseList()

            }catch ( e: Exception){
                _uiState.value = ExpensesUiState.Error(e.message ?: "Error desconocido")
            }
        }

    }

    fun getexpenseRihtId(id: Long):Expense?{
        return (_uiState.value as? ExpensesUiState.Success)?.expenses?.firstOrNull() { it.id == id} // Si no encuentra el gasto, devuelve null
    }
    fun getCategorues(): List<ExpenseCategory>{
        return repo.getCategories()
    }


}