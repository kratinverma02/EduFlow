package com.example.eduflow.data.local.dao

import androidx.room.*
import com.example.eduflow.data.local.entity.SectionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SectionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(section: SectionEntity)

    @Query("SELECT * FROM sections WHERE semesterId = :semesterId ORDER BY name ASC")
    fun getSectionsBySemester(semesterId: Int): Flow<List<SectionEntity>>

    @Delete
    suspend fun delete(section: SectionEntity)

    @Query("SELECT * FROM sections")
    suspend fun getAllSections(): List<SectionEntity>


}