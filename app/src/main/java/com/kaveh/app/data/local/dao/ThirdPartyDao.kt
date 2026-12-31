package com.kaveh.app.data.local.dao
import androidx.room.*
import com.kaveh.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow
@Dao
interface ThirdPartyDao {
    @Query("SELECT * FROM third_party ORDER BY name ASC")
    fun getAllThirdParties(): Flow<List<ThirdPartyEntity>>

    @Query("SELECT * FROM third_party WHERE id = :id")
    suspend fun getThirdPartyById(id: Long): ThirdPartyEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertThirdParty(thirdParty: ThirdPartyEntity): Long
}