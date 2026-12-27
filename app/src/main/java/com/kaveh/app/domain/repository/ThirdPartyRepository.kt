package com.kaveh.app.domain.repository

import com.kaveh.app.domain.model.ThirdPartyModel
import kotlinx.coroutines.flow.Flow

interface ThirdPartyRepository {
    fun getAllThirdParties(): Flow<List<ThirdPartyModel>>
    suspend fun getThirdPartyById(id: Long): ThirdPartyModel?
    suspend fun insertThirdParty(thirdParty: ThirdPartyModel): Long
}
