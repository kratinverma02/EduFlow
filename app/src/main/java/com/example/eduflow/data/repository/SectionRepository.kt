package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.SectionDao
import com.example.eduflow.data.local.entity.SectionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SectionRepository @Inject constructor(
    private val dao: SectionDao
) {
    fun getSectionsBySemester(semesterId: Int): Flow<List<SectionEntity>> =
        dao.getSectionsBySemester(semesterId)

    suspend fun insertSection(section: SectionEntity) = dao.insert(section)
    suspend fun deleteSection(section: SectionEntity) = dao.delete(section)
    suspend fun getAllSections(): List<SectionEntity> {
        return dao.getAllSections()
    }
}