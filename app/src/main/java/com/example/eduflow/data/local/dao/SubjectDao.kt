package com.example.eduflow.data.local.dao

import androidx.room.*
import com.example.eduflow.data.local.entity.SubjectEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectDao {

    @Query("SELECT * FROM subjects ORDER BY subjectId ASC")
    fun getAllSubjects(): Flow<List<SubjectEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(subject: SubjectEntity)

    @Update
    suspend fun update(subject: SubjectEntity)

    @Delete
    suspend fun delete(subject: SubjectEntity)

    @Query("SELECT * FROM subjects")
    suspend fun getSubjectsNow(): List<SubjectEntity>


    @Query("SELECT * FROM subjects WHERE departmentId = :departmentId AND programId = :programId ORDER BY name ASC")
    fun getSubjectsByDeptProgram(departmentId: Int, programId: Int): Flow<List<SubjectEntity>>



}
