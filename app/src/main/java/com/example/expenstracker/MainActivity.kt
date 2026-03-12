package com.example.expenstracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expenstracker.ui.ExpenseScreen
import com.example.expenstracker.ui.theme.ExpensTrackerTheme
import com.example.expenstracker.viewmodel.ExpenseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpensTrackerTheme {
                val viewModel: ExpenseViewModel = viewModel()
                ExpenseScreen(viewModel)
            }
        }
    }
}