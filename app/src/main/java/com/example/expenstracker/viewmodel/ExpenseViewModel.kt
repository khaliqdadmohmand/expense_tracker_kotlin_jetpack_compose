package com.example.expenstracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.expenstracker.data.Expense
import com.example.expenstracker.data.ExpenseDatabase
import com.example.expenstracker.repository.ExpenseRepository
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application): AndroidViewModel(application) {
    private val repository: ExpenseRepository
    val allExpenses: LiveData<List<Expense>>
    val totalExpense: LiveData<Double>

    init {
        val dao = ExpenseDatabase.getDatabase(application).expenseDao()
        repository = ExpenseRepository(dao)
        allExpenses = repository.allExpenses
        totalExpense = repository.totalExpense

    }

    fun addExpense(title: String, amount: Double, date: String){
        viewModelScope.launch {
            repository.insertExpense(
                Expense( title = title, amount =  amount, date =  date )
            )
        }
    }

    fun deleteExpense(expense: Expense){
        viewModelScope.launch {
            repository.deleteExpense(expense)
        }

    }



}