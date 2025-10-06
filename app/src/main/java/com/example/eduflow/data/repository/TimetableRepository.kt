package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.TimetableDao
import com.example.eduflow.data.local.entity.TimetableSlotEntity
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class TimetableRepository @Inject constructor(
    private val dao: TimetableDao
) {
    fun getBySection(sectionId: Int) = dao.getBySection(sectionId)


    private val storage = mutableMapOf<Int, List<TimetableSlotEntity>>() // sectionId -> slots
    fun getTimetableForSection(sectionId: Int) = flowOf(storage[sectionId] ?: emptyList())
    suspend fun saveTimetable(sectionId: Int, slots: List<TimetableSlotEntity>) { storage[sectionId] = slots }
}