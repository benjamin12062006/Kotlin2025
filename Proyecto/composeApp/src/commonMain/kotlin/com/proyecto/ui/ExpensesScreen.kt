package com.proyecto.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.proyecto.getColorsTheme
import com.proyecto.model.Expense
import com.proyecto.presentacion.ExpensesUiState
import org.jetbrains.compose.ui.tooling.preview.Preview
import com.proyecto.utils.SwipeToDeleteContainer
@Composable
@Preview
fun ExpensesScreen(
    uiState: ExpensesUiState,
    onExpenseClick: (Expense) -> Unit,
    modifier: Modifier = Modifier,
    onDeleteExpense: (expense: Expense) -> Unit
) {
    val colors = getColorsTheme()
    when(uiState){
        is ExpensesUiState.Loading -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }
        }
        is ExpensesUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = "Error: ${uiState.message}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

        }
        is ExpensesUiState.Success -> {
            if (uiState.expenses.isEmpty()){
                Box(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "No expenses found. Please add some expenses." ,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }else {
                LazyColumn(
                    modifier = modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    stickyHeader {
                        Column(modifier = Modifier.background(colors.colorBackground)) {
                            ExpensessTotalHeader(uiState.total)
                            AllExpensesHeader()
                        }
                    }
                    items(items = uiState.expenses, key = { it.id }) { item ->
                        SwipeToDeleteContainer(
                            item = item,
                            onDelete = onDeleteExpense
                        ) {
                            ExpenseItem(expense = item, onExpenseClick = onExpenseClick)
                        }
                    }
                }
            }
        }
    }


}


@Composable
fun ExpensessTotalHeader(total: Double) {
    Card(
        shape = RoundedCornerShape(30),
        colors = CardDefaults.cardColors(containerColor = Color.Black), // Usar CardDefaults.cardColors
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().height(130.dp).padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ){
            Text(
                text = "$total",
                fontSize = 30.sp, // Cambiar de dp a sp
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
            Text(
                modifier = Modifier.align(Alignment.CenterEnd),
                text = "USD",
                color = Color.Gray
            )
        }
    }
}

@Composable
fun AllExpensesHeader(){
    val colors = getColorsTheme()

    Row (
        modifier = Modifier.padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            modifier = Modifier.weight(1f),
            text = "All Expenses",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 20.sp,
            color = colors.textColor
        )
        Button(
            shape = RoundedCornerShape(50),
            onClick = {
                // Acción al hacer clic en el botón
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            enabled = false
        ){
            Text(text = "View All")
        }

    }
}


@Composable
fun ExpenseItem(
    expense: Expense, onExpenseClick: (expense: Expense) -> Unit
){
    val colors = getColorsTheme()

    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp).clickable{
            onExpenseClick(expense)
        },
        colors = CardDefaults.cardColors(containerColor = Color.Black), // Usar CardDefaults.cardColors
        shape = RoundedCornerShape(30)
    ) {
        Row (
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Surface(
                modifier = Modifier.size(50.dp),
                shape = RoundedCornerShape(35),
                color = colors.purple
            ) {
                Image(
                    modifier = Modifier.padding(10.dp),
                    imageVector = expense.icon,
                    colorFilter = ColorFilter.tint(Color.White),
                    contentDescription = "Image Icono Expense"
                )
            }
            Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                Text(
                    text = expense.category.name,
                    fontWeight = FontWeight.ExtraBold, // Corregir fontweight a fontWeight
                    color = Color.Gray,
                    fontSize = 18.sp
                )
                Text(
                    text = expense.category.name,
                    fontWeight = FontWeight.SemiBold, // Corregir fontweight a fontWeight
                    color = Color.Gray,
                    fontSize = 15.sp
                )
            }
            Text(
                text = "$${expense.amount}",
                fontWeight = FontWeight.Bold, // Corregir fontweight a fontWeight
                color = Color.Gray,
                fontSize = 20.sp
            )
        }
    }
}