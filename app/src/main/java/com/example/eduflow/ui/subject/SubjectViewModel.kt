package com.example.eduflow.ui.subject

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.SubjectEntity
import com.example.eduflow.data.repository.SubjectRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubjectViewModel @Inject constructor(
    private val repo: SubjectRepository
) : ViewModel() {

    private val _subjects = MutableStateFlow<List<SubjectEntity>>(emptyList())
    val subjects: StateFlow<List<SubjectEntity>> = _subjects

    // ✅ Use injected 'repo', not 'subjectRepo'
    fun loadSubjects(departmentId: Int, programId: Int) {
        viewModelScope.launch {
            _subjects.value = repo.getSubjectsByDeptProgram(departmentId, programId).firstOrNull() ?: emptyList()
        }
    }

    fun addSubject(
        subjectId: String,
        name: String,
        lectureHoursPerWeek: Int,
        labHoursPerWeek: Int,
        departmentId: Int,
        programId: Int
    ) {
        viewModelScope.launch {
            val subject = SubjectEntity(
                subjectId = subjectId,
                name = name,
                lectureHoursPerWeek = lectureHoursPerWeek,
                labHoursPerWeek = labHoursPerWeek,
                departmentId = departmentId,
                programId = programId
            )
            repo.insertSubject(subject) // ✅ use 'repo'
            loadSubjects(departmentId, programId)
        }
    }

    fun deleteSubject(subject: SubjectEntity) {
        viewModelScope.launch { repo.deleteSubject(subject) }
    }
}
