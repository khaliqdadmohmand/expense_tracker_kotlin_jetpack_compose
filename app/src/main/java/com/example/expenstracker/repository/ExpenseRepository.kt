package com.example.expenstracker.repository

import androidx.lifecycle.LiveData
import com.example.expenstracker.data.Expense
import com.example.expenstracker.data.ExpenseDao

class ExpenseRepository(private val dao: ExpenseDao) {

    val allExpenses: LiveData<List<Expense>> = dao.getAllExpenses()
    val totalExpense: LiveData<Double> = dao.getTotalExpenses()

    suspend fun insertExpense(expense: Expense) {
        dao.insertExpense(expense)
    }

    suspend fun deleteExpense(expense: Expense) {
        dao.deleteExpense(expense)
    }

}