package com.example.eduflow.ui.department.program

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduflow.data.local.entity.ProgramEntity
import com.example.eduflow.data.repository.ProgramRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProgramViewModel @Inject constructor(
    private val repo: ProgramRepository
) : ViewModel() {

    private val _selectedDeptId = MutableStateFlow<Int?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val programs: StateFlow<List<ProgramEntity>> =
        _selectedDeptId.filterNotNull()
            .flatMapLatest { repo.getProgramsByDepartment(it) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun loadPrograms(deptId: Int) {
        _selectedDeptId.value = deptId
    }

    fun addProgram(name: String, description: String?, deptId: Int) {
        viewModelScope.launch {
            repo.insertProgram(ProgramEntity(departmentId = deptId, name = name, description = description))
        }
    }

    fun deleteProgram(program: ProgramEntity) {
        viewModelScope.launch { repo.deleteProgram(program) }
    }
}