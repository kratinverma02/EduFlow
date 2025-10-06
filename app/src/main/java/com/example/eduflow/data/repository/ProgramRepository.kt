package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.ProgramDao
import com.example.eduflow.data.local.entity.ProgramEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProgramRepository @Inject constructor(
    private val dao: ProgramDao
) {
    fun getProgramsByDepartment(deptId: Int): Flow<List<ProgramEntity>> =
        dao.getProgramsByDepartment(deptId)

    suspend fun insertProgram(program: ProgramEntity) = dao.insert(program)
    suspend fun deleteProgram(program: ProgramEntity) = dao.delete(program)
    suspend fun getProgramById(id: Int): ProgramEntity? = dao.getProgramById(id)
}