package com.example.eduflow.ui.timetable

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.FacultyEntity
import com.example.eduflow.data.local.entity.SubjectEntity
import com.example.eduflow.data.local.entity.TimetableSlotEntity
import com.example.eduflow.data.repository.*
import com.example.eduflow.ui.geneticalgorithm.GeneticScheduler
import com.example.eduflow.utils.TimetableExporter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TimetableViewModel @Inject constructor(
    private val sectionRepo: SectionRepository,
    private val semesterRepo: SemesterRepository,
    private val programRepo: ProgramRepository,
    private val subjectRepo: SubjectRepository,
    private val facultyRepo: FacultyRepository,
    private val timetableRepo: TimetableRepository
) : ViewModel() {

    private val _slots = MutableStateFlow<List<TimetableSlotEntity>>(emptyList())
    val slots: StateFlow<List<TimetableSlotEntity>> = _slots.asStateFlow()

    private val _isGenerating = MutableStateFlow(false)
    val isGenerating: StateFlow<Boolean> = _isGenerating.asStateFlow()

    val generatedTimetables = MutableStateFlow<List<SectionTimetable>>(emptyList())

    data class SectionTimetable(
        val sectionId: Int,
        val sectionName: String,
        val generatedAt: String,
        val slots: List<TimetableSlotEntity>
    )

    // Load timetable for a section
    fun loadTimetable(sectionId: Int) {
        viewModelScope.launch {
            val slots = timetableRepo.getTimetableForSection(sectionId).firstOrNull() ?: emptyList()
            _slots.value = slots
        }
    }

    // Generate timetable for a section
    fun generateTimetable(sectionId: Int) {
        viewModelScope.launch(Dispatchers.Default) {
            _isGenerating.value = true
            try {
                val section = sectionRepo.getAllSections().firstOrNull { it.id == sectionId } ?: return@launch
                val semester = semesterRepo.getSemesterById(section.semesterId) ?: return@launch
                val programId = semester.programId
                val program = programRepo.getProgramById(programId) ?: return@launch
                val deptId = program.departmentId

                val subjects = subjectRepo.getSubjectsByDeptProgram(deptId, programId).firstOrNull() ?: emptyList()
                val faculties = facultyRepo.getFacultiesByDeptProgram(deptId, programId).firstOrNull() ?: emptyList()

                val slots = GeneticScheduler.generate(sectionId, subjects, faculties)

                timetableRepo.saveTimetable(sectionId, slots)
                _slots.value = slots

                // Update generatedTimetables list
                val updatedList = generatedTimetables.value.toMutableList()
                val now = java.time.LocalDateTime.now().toString()
                val sectionName = section.name
                val existingIndex = updatedList.indexOfFirst { it.sectionId == sectionId }
                val newTimetable = SectionTimetable(sectionId, sectionName, now, slots)
                if (existingIndex >= 0) updatedList[existingIndex] = newTimetable
                else updatedList.add(newTimetable)
                generatedTimetables.value = updatedList
            } finally {
                _isGenerating.value = false
            }
        }
    }

    fun getAllSubjects() = subjectRepo.getAllSubjects()
    fun getAllFaculties() = facultyRepo.getAllFaculties()
}
