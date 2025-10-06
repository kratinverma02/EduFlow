package com.example.eduflow.ui.department

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.DepartmentEntity
import com.example.eduflow.data.repository.DepartmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DepartmentViewModel @Inject constructor(
    private val repository: DepartmentRepository
) : ViewModel() {

    val departments: StateFlow<List<DepartmentEntity>> =
        repository.getAllDepartments()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addDepartment(name: String, description: String?) {
        viewModelScope.launch {
            repository.insertDepartment(DepartmentEntity(name = name, description = description))
        }
    }

    fun updateDepartment(dept: DepartmentEntity) {
        viewModelScope.launch { repository.updateDepartment(dept) }
    }

    fun deleteDepartment(dept: DepartmentEntity) {
        viewModelScope.launch { repository.deleteDepartment(dept) }
    }
}