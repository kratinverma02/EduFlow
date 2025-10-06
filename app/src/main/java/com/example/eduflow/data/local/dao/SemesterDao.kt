package com.example.eduflow.data.local.dao

import androidx.room.*
import com.example.eduflow.data.local.entity.SemesterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SemesterDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(semester: SemesterEntity)

    @Query("SELECT * FROM semesters WHERE programId = :programId ORDER BY number ASC")
    fun getSemestersByProgram(programId: Int): Flow<List<SemesterEntity>>

    @Delete
    suspend fun delete(semester: SemesterEntity)

    @Query("SELECT * FROM semesters WHERE id = :id LIMIT 1")
    suspend fun getSemesterById(id: Int): SemesterEntity?


}