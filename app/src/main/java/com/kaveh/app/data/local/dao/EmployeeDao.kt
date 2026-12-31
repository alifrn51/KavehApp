package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employee WHERE (:activeOnly = 0 OR isActive = 1) ORDER BY fullName ASC")
    fun getAllEmployees(activeOnly: Boolean): Flow<List<EmployeeEntity>>

    @Query("SELECT * FROM employee WHERE id = :id")
    suspend fun getEmployeeById(id: Long): EmployeeEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertEmployee(employee: EmployeeEntity): Long

    @Update
    suspend fun updateEmployee(employee: EmployeeEntity)
}