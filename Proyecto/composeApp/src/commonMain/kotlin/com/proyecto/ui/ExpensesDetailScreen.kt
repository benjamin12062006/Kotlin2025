package com.proyecto.ui
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.proyecto.model.Expense
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.proyecto.data.TitleTopBarTypes
import com.proyecto.getColorsTheme
import com.proyecto.model.ExpenseCategory
import com.proyecto.navigation.AppNavigator
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditExpenseScreenPlaceholder(
    expeseToEdit: Expense? = null,
    categoryList: List<ExpenseCategory> = emptyList(),
    onSaveExpense: (Expense) -> Unit = {},
    navigator: AppNavigator,
    modifier: Modifier = Modifier
) {
    val colors = getColorsTheme()
    var price by remember { mutableStateOf(expeseToEdit?.amount ?: 0.0) }
    var categorySelected by remember {
        mutableStateOf(
            expeseToEdit?.category?.name ?: "Selected Category"
        )
    }
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )
    val keyboardController = LocalSoftwareKeyboardController.current
    val scope = rememberCoroutineScope()
    var description by remember { mutableStateOf(expeseToEdit?.description  ?: "") }
    var navigator = AppNavigator()

    Column(
        modifier = Modifier.fillMaxSize().padding(vertical = 156.dp, horizontal = 16.dp),
    ) {
        ExepenseAmount(
            priceContent = price,
            onPriceChange = { price = it },
            keyboardController = keyboardController
        )
        Spacer(modifier = Modifier.height(30.dp))

        // Botón para abrir el selector de categor��as
        ExpenseTypeSelector(
            categotySelected = categorySelected,
            openBottomShett = {
                scope.launch {
                    showBottomSheet = true
//                    sheetState.show()
                }
            }
        )
        Spacer(modifier = Modifier.height(30.dp))
        expenseDescription(
            descriptionContent = description,
            onDescriptionChange = {
                description = it
            },
            keyBoardController = keyboardController
        )
        Spacer(modifier = Modifier.weight(1f))
        Button(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(45)),
            onClick = {
                val expense = Expense(
                    amount = price,
                    category = ExpenseCategory.valueOf(categorySelected),
                    description = description
                )
                val expenseFromEdir = expeseToEdit?.id?.let { expense.copy(id = it)  }?: expense
                onSaveExpense(expenseFromEdir)
                navigator.navigateToHome()

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.purple,
                contentColor = Color.White
            ),
            enabled = price != 0.0 && categorySelected.isNotBlank() && description.isNotBlank()
        ){
            expeseToEdit?.let{
                Text(text = TitleTopBarTypes.EDIT_EXPENSE.value )
                return@Button //  Salimos de la lambda del botón
            }
            Text(text = TitleTopBarTypes.ADD_EXPENSE.value)
        }
    }


    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState
        ) {
            CategoryBottomSheetContent(categoryList) { selectedCategory ->
                categorySelected = selectedCategory.name
                showBottomSheet = false
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExepenseAmount(
    priceContent: Double,
    onPriceChange: (Double) -> Unit,
    keyboardController: SoftwareKeyboardController?
) {
    var text by remember { mutableStateOf(if (priceContent > 0) priceContent.toString() else "") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
    ) {
        Text(
            text = "Amount",
            fontSize = 20.sp,
            color = Color.Gray,
            fontWeight = FontWeight.SemiBold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Número pequeño a la izquierda
            Text(
                text = if (priceContent > 0) "${priceContent}" else "0.0",
                fontSize = 16.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.weight(0.3f)
            )

            // Campo de edición en el centro
            Box(
                modifier = Modifier.weight(0.4f),
                contentAlignment = Alignment.Center
            ) {
                BasicTextField(
                    value = text,
                    onValueChange = { newText ->
                        // Filtrar solo números y punto decimal
                        val filteredText = newText.filter { it.isDigit() || it == '.' }

                        // Permitir solo un punto decimal
                        if (filteredText.count { it == '.' } <= 1) {
                            text = filteredText

                            // Convertir a Double y actualizar el precio
                            val doubleValue = filteredText.toDoubleOrNull() ?: 0.0
                            onPriceChange(doubleValue)
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            keyboardController?.hide()
                        }
                    ),
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color.Black
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    decorationBox = { innerTextField ->
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (text.isEmpty()) {
                                Text(
                                    text = "0.0",
                                    fontSize = 24.sp,
                                    color = Color.LightGray,
                                    textAlign = TextAlign.Center
                                )
                            }
                            innerTextField()
                        }
                    }
                )
            }

            // USD a la derecha
            Text(
                text = "USD",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Gray,
                modifier = Modifier.weight(0.3f),
                textAlign = TextAlign.End
            )
        }

        HorizontalDivider(
            color = Color.Black,
            thickness = 2.dp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun ExpenseTypeSelector(
    categotySelected: String,
    openBottomShett: () -> Unit
){
    var colors = getColorsTheme()
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
            Text(
                modifier = Modifier.padding(bottom = 16.dp ),
                text = "Category",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )
            Text(
                text = categotySelected,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textColor
            )
        }
        IconButton(
            modifier = Modifier.clip(RoundedCornerShape(35)).background(colors.colorArrowRound),
            onClick = {
                openBottomShett.invoke() // Abre el bottom sheet
            }
        ){
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Open Category Selector",
                tint = colors.textColor
            )
        }
    }
}

@Composable
private fun expenseDescription(
    descriptionContent: String,
    onDescriptionChange: (String) -> Unit,
    keyBoardController: SoftwareKeyboardController?
) {
    var text by remember { mutableStateOf(descriptionContent) }
    val colors = getColorsTheme()

    Column {
        Text(
            text = "Description",
            fontSize = 20.sp,
            color = Color.Gray,
            fontWeight = FontWeight.SemiBold
        )
        TextField(
            modifier = Modifier.fillMaxWidth(),
            onValueChange = { newText ->
                if (newText.length <= 200) {
                    text = newText
                    onDescriptionChange(newText)
                }
            },
            value = text,
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = colors.textColor,
                unfocusedIndicatorColor = colors.textColor,
                focusedTextColor = colors.textColor,
                unfocusedTextColor = colors.textColor,
                cursorColor = colors.textColor,
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            ),
            textStyle = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
            keyboardActions = KeyboardActions (
                onDone = {
                    keyBoardController?.hide()
                }
            )
        )
        Divider(color = Color.Black, thickness = 2.dp)
    }
}



@Composable
fun CategoryBottomSheetContent(
    categories: List<ExpenseCategory>,
    onCategorySelected: (ExpenseCategory) -> Unit
) {
    LazyVerticalGrid(
        modifier = Modifier.padding(17.dp),
        columns = GridCells.Fixed(3),
        verticalArrangement = Arrangement.Center,
        horizontalArrangement = Arrangement.Center
    ) {
        items(categories) { category ->
            CategoryItem(category, onCategorySelected)
        }
    }
}

@Composable
fun CategoryItem(category: ExpenseCategory, onCategorySelected: (ExpenseCategory) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(8.dp).clickable {
            onCategorySelected(category)
        },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier.size(40.dp).clip(CircleShape),
            imageVector = category.icon,
            contentDescription = "category icon",
            contentScale = ContentScale.Crop
        )
        Text(text = category.name)
    }
}
