package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.SubjectDao
import com.example.eduflow.data.local.entity.SubjectEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SubjectRepository @Inject constructor(
    private val dao: SubjectDao
) {
    fun getAllSubjects(): Flow<List<SubjectEntity>> = dao.getAllSubjects()
    suspend fun insertSubject(subject: SubjectEntity) = dao.insert(subject)
    suspend fun updateSubject(subject: SubjectEntity) = dao.update(subject)
    suspend fun deleteSubject(subject: SubjectEntity) = dao.delete(subject)
    suspend fun getSubjectsNow(): List<SubjectEntity> = dao.getSubjectsNow()

    fun getSubjectsByDeptProgram(departmentId: Int, programId: Int): Flow<List<SubjectEntity>> =
        dao.getSubjectsByDeptProgram(departmentId, programId)

}
