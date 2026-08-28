package com.example.userprofileregistration.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.userprofileregistration.model.AppDatabase
import com.example.userprofileregistration.model.UserProfile
import com.example.userprofileregistration.repo.UserProfileRepository
import kotlinx.coroutines.launch

class UserProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserProfileRepository
    val allProfiles: LiveData<List<UserProfile>>

    init {
        val dao = AppDatabase.getDatabase(application).userProfileDao()
        repository = UserProfileRepository(dao)
        allProfiles = repository.allProfiles
    }

    fun insert(profile: UserProfile) = viewModelScope.launch {
        repository.insert(profile)
    }

    fun update(profile: UserProfile) = viewModelScope.launch {
        repository.update(profile)
    }

    fun delete(profile: UserProfile) = viewModelScope.launch {
        repository.delete(profile)
    }
}