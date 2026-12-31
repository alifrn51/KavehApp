package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expense WHERE epochDay BETWEEN :startDay AND :endDay ORDER BY epochDay DESC")
    fun getExpensesForPeriod(startDay: Long, endDay: Long): Flow<List<ExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertExpense(expense: ExpenseEntity): Long
}
