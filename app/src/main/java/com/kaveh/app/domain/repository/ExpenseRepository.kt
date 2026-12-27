package com.kaveh.app.domain.repository

import com.kaveh.app.core.util.AppResult
import com.kaveh.app.domain.model.ExpenseModel
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getExpensesForPeriod(startEpochDay: Long, endEpochDay: Long): Flow<List<ExpenseModel>>
    suspend fun recordExpense(expense: ExpenseModel): AppResult<Long>
}
