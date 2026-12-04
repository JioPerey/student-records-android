package com.example.studentrecords

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentrecords.data.AppDatabase
import com.example.studentrecords.data.Student
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).studentDao()

    val searchText = MutableStateFlow("")

    @OptIn(ExperimentalCoroutinesApi::class)
    val students: StateFlow<List<Student>> = searchText
        .flatMapLatest { searchValue -> dao.search(searchValue) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addStudent(student: Student) {
        viewModelScope.launch {
            dao.insert(student)
        }
    }

    fun updateStudent(student: Student) {
        viewModelScope.launch {
            dao.update(student)
        }
    }

    fun deleteStudent(student: Student) {
        viewModelScope.launch {
            dao.delete(student)
        }
    }

    suspend fun getStudent(id: Int): Student? {
        return dao.getById(id)
    }
}
