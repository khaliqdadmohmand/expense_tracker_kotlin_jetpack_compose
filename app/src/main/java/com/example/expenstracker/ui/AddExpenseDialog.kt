package com.example.expenstracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*

@Composable
fun AddExpenseDialog(onAdd: (String, Double) -> Unit, onDismiss: () -> Unit){

    var title by remember { mutableStateOf("")}
    var amount by remember { mutableStateOf("")}

    AlertDialog (
        onDismissRequest = {},
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Dismiss")
            }
        },
        confirmButton = {
            Button(onClick = {
                onAdd(title, amount.toDouble())
            }) {
                Text("Add")
            }
        },
        title = { Text("Add Expnse") },
        text = {
            Column {
                TextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") }

                )
                TextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") }
                )
            }
        }

    )


}