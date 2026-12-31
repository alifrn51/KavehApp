package com.kaveh.app.data.repository
import com.kaveh.app.core.util.AppError
import com.kaveh.app.core.util.AppResult
import com.kaveh.app.data.local.dao.ExpenseDao
import com.kaveh.app.di.IoDispatcher
import com.kaveh.app.domain.model.ExpenseModel
import com.kaveh.app.domain.repository.ExpenseRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDao: ExpenseDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : ExpenseRepository {
    override fun getExpensesForPeriod(startEpochDay: Long, endEpochDay: Long): Flow<List<ExpenseModel>> {
        return expenseDao.getExpensesForPeriod(startEpochDay, endEpochDay).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun recordExpense(expense: ExpenseModel): AppResult<Long> = withContext(ioDispatcher) {
        try {
            val id = expenseDao.insertExpense(expense.toEntity())
            AppResult.Success(id)
        } catch (e: Exception) {
            AppResult.Error(AppError.DatabaseError(e))
        }
    }
}