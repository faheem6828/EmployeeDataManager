package com.example.userprofileregistration.repo

import androidx.lifecycle.LiveData
import com.example.userprofileregistration.model.UserProfile
import com.example.userprofileregistration.model.UserProfileDao

class UserProfileRepository(private val dao: UserProfileDao) {

    val allProfiles: LiveData<List<UserProfile>> = dao.getAllProfiles()

    suspend fun insert(profile: UserProfile) {
        dao.insert(profile)
    }

    suspend fun update(profile: UserProfile) {
        dao.update(profile)
    }

    suspend fun delete(profile: UserProfile) {
        dao.delete(profile)
    }
}