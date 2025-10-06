package com.example.eduflow.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.DepartmentEntity
import com.example.eduflow.data.local.entity.ProgramEntity
import com.example.eduflow.data.local.entity.SemesterEntity
import com.example.eduflow.data.local.entity.SectionEntity
import com.example.eduflow.data.repository.DepartmentRepository
import com.example.eduflow.data.repository.ProgramRepository
import com.example.eduflow.data.repository.SemesterRepository
import com.example.eduflow.data.repository.SectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val departmentRepo: DepartmentRepository,
    private val programRepo: ProgramRepository,
    private val semesterRepo: SemesterRepository,
    private val sectionRepo: SectionRepository
) : ViewModel() {

    private val _selectedDepartment = MutableStateFlow<DepartmentEntity?>(null)
    val selectedDepartment = _selectedDepartment.asStateFlow()

    private val _selectedProgram = MutableStateFlow<ProgramEntity?>(null)
    val selectedProgram = _selectedProgram.asStateFlow()

    private val _selectedSemester = MutableStateFlow<SemesterEntity?>(null)
    val selectedSemester = _selectedSemester.asStateFlow()

    private val _selectedSection = MutableStateFlow<SectionEntity?>(null)
    val selectedSection = _selectedSection.asStateFlow()

    val departments: StateFlow<List<DepartmentEntity>> =
        departmentRepo.getAllDepartments()
            .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val programs: StateFlow<List<ProgramEntity>> =
        _selectedDepartment.flatMapLatest { dept ->
            if (dept != null) programRepo.getProgramsByDepartment(dept.id)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val semesters: StateFlow<List<SemesterEntity>> =
        _selectedProgram.flatMapLatest { program ->
            if (program != null) semesterRepo.getSemestersByProgram(program.id)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val sections: StateFlow<List<SectionEntity>> =
        _selectedSemester.flatMapLatest { sem ->
            if (sem != null) sectionRepo.getSectionsBySemester(sem.id)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun onDepartmentSelected(dept: DepartmentEntity?) {
        _selectedDepartment.value = dept
        _selectedProgram.value = null
        _selectedSemester.value = null
        _selectedSection.value = null
    }

    fun onProgramSelected(program: ProgramEntity?) {
        _selectedProgram.value = program
        _selectedSemester.value = null
        _selectedSection.value = null
    }

    fun onSemesterSelected(semester: SemesterEntity?) {
        _selectedSemester.value = semester
        _selectedSection.value = null
    }

    fun onSectionSelected(section: SectionEntity?) {
        _selectedSection.value = section
    }

    fun getSelectedSectionId(): Int? = _selectedSection.value?.id
}
