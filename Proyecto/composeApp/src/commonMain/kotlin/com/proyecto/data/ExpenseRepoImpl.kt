package com.proyecto.data

import com.proyecto.db.Database
import com.proyecto.domain.ExpenseRepository
import com.proyecto.model.Expense
import com.proyecto.model.ExpenseCategory
import com.proyecto.model.NetWorkExpense
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType


//private const val BASE_URL = "http://192.168.5.173:8080"
private const val BASE_URL = "https://3ab0ff8a2b6d.ngrok-free.app"
// https://3ab0ff8a2b6d.ngrok-free.app
class ExpenseRepoImpl(
    private val appDatabase: Database,
    private val httpClient : HttpClient
) : ExpenseRepository {

    private val queries = appDatabase.expenseDbQueries

    override suspend fun getAllExpenses(): List<Expense> {
        return try {
            // Siempre obtener datos de la API primero
            val networkResponse = httpClient.get("$BASE_URL/expenses").body<List<NetWorkExpense>>()
            val apiExpenses = networkResponse.map { netWorkExpense ->
                Expense(
                    id = netWorkExpense.id,
                    amount = netWorkExpense.amount,
                    category = ExpenseCategory.fromString(netWorkExpense.categoryName),
                    description = netWorkExpense.description
                )
            }

            // Sincronizar con la base de datos local
            syncWithLocalDatabase(apiExpenses)

            // Devolver los datos de la API (fuente de verdad)
            apiExpenses
        } catch (e: Exception) {
            // Si falla la API, usar datos locales
            queries.selectAll().executeAsList().map {
                Expense(
                    id = it.id,
                    amount = it.amount,
                    category = ExpenseCategory.fromString(it.categoryName),
                    description = it.description
                )
            }
        }
    }

    private suspend fun syncWithLocalDatabase(apiExpenses: List<Expense>) {
        val localExpenses = queries.selectAll().executeAsList()
        val localIds = localExpenses.map { it.id }.toSet()
        val apiIds = apiExpenses.map { it.id }.toSet()

        queries.transaction {
            // Eliminar gastos que ya no existen en la API
            localIds.forEach { localId ->
                if (localId !in apiIds) {
                    queries.delete(localId)
                }
            }

            // Insertar o actualizar gastos de la API
            apiExpenses.forEach { expense ->
                if (expense.id in localIds) {
                    // Actualizar existente
                    queries.update(
                        amount = expense.amount,
                        categoryName = expense.category.name,
                        description = expense.description,
                        id = expense.id
                    )
                } else {
                    // Insertar nuevo con ID específico de la API
                    queries.insertWithId(
                        id = expense.id,
                        amount = expense.amount,
                        categoryName = expense.category.name,
                        description = expense.description
                    )
                }
            }
        }
    }

    override suspend fun addExpense(expense: Expense) {
        queries.transaction {
            queries.insert(
                amount = expense.amount,
                categoryName = expense.category.name,
                description = expense.description
            )
        }
        try {
            httpClient.post("$BASE_URL/expenses") {
                contentType(ContentType.Application.Json)
                setBody(NetWorkExpense(
                    amount = expense.amount,
                    categoryName = expense.category.name,
                    description = expense.description
                ))
            }
        } catch (e: Exception) {
            // Error de red - continuar
        }
    }

    override suspend fun editExpense(expense: Expense) {
        queries.transaction {
            queries.update(
                amount = expense.amount,
                categoryName = expense.category.name,
                description = expense.description,
                id = expense.id
            )
        }

        try {
            val response = httpClient.put("$BASE_URL/expenses/${expense.id}") {
                contentType(ContentType.Application.Json)
                setBody(NetWorkExpense(
                    id = expense.id,
                    amount = expense.amount,
                    categoryName = expense.category.name,
                    description = expense.description
                ))
            }

            if (response.status.value == 404) {
                httpClient.post("$BASE_URL/expenses") {
                    contentType(ContentType.Application.Json)
                    setBody(NetWorkExpense(
                        amount = expense.amount,
                        categoryName = expense.category.name,
                        description = expense.description
                    ))
                }
            }
        } catch (e: Exception) {
            // Error de red - continuar
        }
    }

    override fun getCategories(): List<ExpenseCategory> {
        return queries.categoryName().executeAsList().map { categoryName ->
            ExpenseCategory.fromString(categoryName)
        }
    }

    override suspend fun deleteExpense(id: Long){
        try {
            httpClient.delete("$BASE_URL/expenses/${id}")
            queries.transaction {
                queries.delete(id)
            }
        } catch (e: Exception) {
            // Error de red - continuar
        }
    }
}