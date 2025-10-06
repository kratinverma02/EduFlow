package com.example.eduflow.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.eduflow.data.local.entity.TimetableSlotEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TimetableDao {
    @Query("SELECT * FROM timetable_slots WHERE sectionId = :sectionId ORDER BY dayOfWeek, hour")
    fun getBySection(sectionId: Int): Flow<List<TimetableSlotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(slots: List<TimetableSlotEntity>)

    @Query("DELETE FROM timetable_slots WHERE sectionId = :sectionId")
    suspend fun clearBySection(sectionId: Int)
}