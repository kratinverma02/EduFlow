package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.FacultyDao
import com.example.eduflow.data.local.entity.FacultyEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FacultyRepository @Inject constructor(
    private val dao: FacultyDao
) {
    fun getAllFaculty(): Flow<List<FacultyEntity>> = dao.getAllFaculty()
    suspend fun insertFaculty(faculty: FacultyEntity) = dao.insert(faculty)
    suspend fun updateFaculty(faculty: FacultyEntity) = dao.update(faculty)
    suspend fun deleteFaculty(faculty: FacultyEntity) = dao.delete(faculty)
    suspend fun getFacultiesNow(): List<FacultyEntity> = dao.getFacultiesNow()
    fun getAllFaculties(): Flow<List<FacultyEntity>> = dao.getAllFaculties()

    // NEW
    fun getFacultiesByDeptProgram(deptId: Int, progId: Int): Flow<List<FacultyEntity>> =
        dao.getFacultiesByDeptProgram(deptId, progId)


}
