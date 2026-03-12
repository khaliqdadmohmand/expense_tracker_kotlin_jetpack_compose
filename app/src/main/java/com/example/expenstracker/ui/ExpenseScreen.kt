package com.example.expenstracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expenstracker.viewmodel.ExpenseViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ExpenseScreen(viewModel: ExpenseViewModel){
    var showDialog by remember { mutableStateOf(false) }
    val expenses by viewModel.allExpenses.observeAsState(emptyList())
    val total by viewModel.totalExpense.observeAsState()
    val safeTotal = total ?: 0.0

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Expense")
            }
        }

    ){ padding ->
        Column {
            Text(text = "Total Expenses: RM $safeTotal", fontSize = 22.sp, modifier = Modifier.padding(16.dp))
            LazyColumn {
                items(expenses){exp->
                    ExpenseItem(expense = exp, onDelete = { viewModel.deleteExpense(exp) })

                }
            }

        }
    }

    if (showDialog){
        AddExpenseDialog(onAdd = {title, amount ->
            val date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(java.util.Date())
            viewModel.addExpense(title, amount, date)

        }, onDismiss = { showDialog = false })
    }



}
