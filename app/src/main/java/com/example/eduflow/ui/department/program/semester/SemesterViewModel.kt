package com.example.eduflow.ui.department.program.semester

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.SemesterEntity
import com.example.eduflow.data.repository.SemesterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SemesterViewModel @Inject constructor(
    private val repo: SemesterRepository
) : ViewModel() {

    private val _semesters = MutableStateFlow<List<SemesterEntity>>(emptyList())
    val semesters: StateFlow<List<SemesterEntity>> = _semesters

    fun loadSemesters(programId: Int) {
        viewModelScope.launch {
            repo.getSemestersByProgram(programId).collect { _semesters.value = it }
        }
    }

    fun addSemester(programId: Int, number: Int) {
        viewModelScope.launch {
            repo.insertSemester(SemesterEntity(programId = programId, number=number))
        }
    }

    fun deleteSemester(semester: SemesterEntity) {
        viewModelScope.launch {
            repo.deleteSemester(semester)
        }
    }
}
