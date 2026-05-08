package com.example.dataapp.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dataapp.Data.models.StudentModel
import com.example.dataapp.Data.repository.StudentRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val students: List<StudentModel>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

class HomeScreenViewModel : ViewModel() {

    private val repository = StudentRepository()

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        fetchStudents()
    }

    fun fetchStudents() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                val students = repository.getAllStudents()
                _uiState.value = HomeUiState.Success(students)
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun searchStudents(query: String) {
        searchJob?.cancel()
        if (query.isBlank()) {
            fetchStudents()
            return
        }
        searchJob = viewModelScope.launch {
            delay(300) // Debounce
            _uiState.value = HomeUiState.Loading
            try {
                val students = repository.searchStudents(query)
                _uiState.value = HomeUiState.Success(students)
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error(e.message ?: "Search failed")
            }
        }
    }

    fun addStudent(name: String, email: String, pass: String, age: Int, course: String) {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                repository.signUp(email, pass, name, age, course)
                fetchStudents()
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Failed to add student: ${e.message}")
            }
        }
    }

    fun registerAllSamples(samples: List<Map<String, Any>>) {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            var successCount = 0
            var failCount = 0
            
            samples.forEach { sample ->
                try {
                    val name = sample["name"] as String
                    val email = sample["email"] as String
                    val pass = sample["password"] as String
                    val age = sample["age"] as Int
                    val course = sample["course"] as String
                    
                    repository.signUp(email, pass, name, age, course)
                    successCount++
                    // Supabase Auth has rate limits for signups, adding a delay
                    delay(1000) 
                } catch (e: Exception) {
                    failCount++
                    println("Failed to register ${sample["email"]}: ${e.message}")
                }
            }
            
            fetchStudents()
            if (failCount > 0) {
                // If some failed, we still show success but maybe a log or local state update
                // For now, just ensuring fetchStudents happens
            }
        }
    }

    fun updateStudent(student: StudentModel) {
        viewModelScope.launch {
            try {
                repository.updateStudent(student)
                fetchStudents()
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Failed to update student: ${e.message}")
            }
        }
    }

    fun deleteStudent(id: String) {
        viewModelScope.launch {
            try {
                repository.deleteStudent(id)
                fetchStudents()
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Failed to delete student: ${e.message}")
            }
        }
    }
}
