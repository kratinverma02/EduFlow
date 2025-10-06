package com.example.eduflow.data.local.dao

import androidx.room.*
import com.example.eduflow.data.local.entity.FacultyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FacultyDao {

    @Query("SELECT * FROM faculty ORDER BY name ASC")
    fun getAllFaculty(): Flow<List<FacultyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(faculty: FacultyEntity)

    @Update
    suspend fun update(faculty: FacultyEntity)

    @Delete
    suspend fun delete(faculty: FacultyEntity)

    @Query("SELECT * FROM faculty")
    suspend fun getFacultiesNow(): List<FacultyEntity>

    @Query("SELECT * FROM faculty ORDER BY name ASC")
    fun getAllFaculties(): Flow<List<FacultyEntity>>

    // NEW: filtered by department + program
    @Query("SELECT * FROM faculty WHERE departmentId = :deptId AND programId = :progId ORDER BY name ASC")
    fun getFacultiesByDeptProgram(deptId: Int, progId: Int): Flow<List<FacultyEntity>>
}
