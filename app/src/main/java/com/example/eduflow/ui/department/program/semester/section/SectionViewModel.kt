package com.example.eduflow.ui.department.program.semester.section


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.SectionEntity
import com.example.eduflow.data.repository.SectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SectionViewModel @Inject constructor(
    private val repo: SectionRepository
) : ViewModel() {

    private val _sections = MutableStateFlow<List<SectionEntity>>(emptyList())
    val sections: StateFlow<List<SectionEntity>> = _sections

    fun loadSections(semesterId: Int) {
        viewModelScope.launch {
            repo.getSectionsBySemester(semesterId).collect { _sections.value = it }
        }
    }

    fun addSection(semesterId: Int, name: String) {
        viewModelScope.launch {
            repo.insertSection(SectionEntity(semesterId = semesterId, name = name))
        }
    }

    fun deleteSection(section: SectionEntity) {
        viewModelScope.launch {
            repo.deleteSection(section)
        }
    }
}