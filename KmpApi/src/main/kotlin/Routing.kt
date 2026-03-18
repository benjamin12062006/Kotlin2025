package com.ApiProject

import com.ApiProject.routes.expenseRoute
import data.model.expenses
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        expenseRoute()
    }
}
