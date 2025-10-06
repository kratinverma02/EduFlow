package com.example.eduflow.ui.faculty

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.FacultyEntity
import com.example.eduflow.data.repository.FacultyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FacultyViewModel @Inject constructor(
    private val facultyRepo: FacultyRepository
) : ViewModel() {

    private val _faculties = MutableStateFlow<List<FacultyEntity>>(emptyList())
    val faculties: StateFlow<List<FacultyEntity>> = _faculties.asStateFlow()

    // Load only faculty of selected department + program
    fun loadFaculties(departmentId: Int, programId: Int) {
        viewModelScope.launch {
            _faculties.value = facultyRepo.getFacultiesByDeptProgram(departmentId, programId)
                .firstOrNull() ?: emptyList()
        }
    }

    // Add new faculty automatically attached to department + program
    fun addFaculty(
        name: String,
        workload: Int,
        departmentId: Int,
        programId: Int,
        subjectExpertise: String
    ) {
        viewModelScope.launch {
            val faculty = FacultyEntity(
                name = name,
                workload = workload,
                departmentId = departmentId,
                programId = programId,
                subjectExpertise= subjectExpertise
            )
            facultyRepo.insertFaculty(faculty)
            loadFaculties(departmentId, programId)
        }
    }
}
