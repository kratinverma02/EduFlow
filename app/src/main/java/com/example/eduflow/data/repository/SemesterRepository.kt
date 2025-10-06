package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.SemesterDao
import com.example.eduflow.data.local.entity.SemesterEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SemesterRepository @Inject constructor(
    private val dao: SemesterDao
) {
    fun getSemestersByProgram(programId: Int): Flow<List<SemesterEntity>> =
        dao.getSemestersByProgram(programId)

    suspend fun insertSemester(semester: SemesterEntity) = dao.insert(semester)
    suspend fun deleteSemester(semester: SemesterEntity) = dao.delete(semester)
    suspend fun getSemesterById(id: Int): SemesterEntity? = dao.getSemesterById(id)
}