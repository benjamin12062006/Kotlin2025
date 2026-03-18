// Modelo de datos para Expense
package data.model

import kotlinx.serialization.Serializable


val expenses = mutableListOf(
    Expense(id = 0, amount = 50.0, categoryName = "GROCERIES", description = "Weekly grocery shopping"),
    Expense(id = 1, amount = 20.0, categoryName = "PARTY", description = "Birthday party supplies"),
    Expense(id = 2, amount = 15.0, categoryName = "SNACKS", description = "Snacks for movie night"),
    Expense(id = 3, amount = 5.0, categoryName = "COFFEE", description = "Morning coffee"),
    Expense(id = 4, amount = 100.0, categoryName = "CAR", description = "Car maintenance"),
    Expense(id = 5, amount = 200.0, categoryName = "HOUSE", description = "Home repairs"),
    Expense(id = 6, amount = 30.0, categoryName = "OTHER", description = "Miscellaneous expenses")
)



@Serializable
data class Expense(
    val id: Long = -1,
    val amount: Double,
    val categoryName: String,
    val description: String,
)