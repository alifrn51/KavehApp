package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface PayrollDao {
    @Query("SELECT * FROM payroll_period WHERE yearJalali = :year AND monthJalali = :month LIMIT 1")
    fun getPayrollPeriod(year: Int, month: Int): Flow<PayrollPeriodEntity?>

    @Query("SELECT * FROM payroll_settlement WHERE payrollPeriodId = :periodId")
    fun getSettlementsForPeriod(periodId: Long): Flow<List<PayrollSettlementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeriod(period: PayrollPeriodEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSettlements(settlements: List<PayrollSettlementEntity>)

    @Query("UPDATE payroll_period SET isSettled = 1 WHERE id = :periodId")
    suspend fun markPeriodSettled(periodId: Long)
}