package com.example.eduflow.data.local.dao

import androidx.room.*
import com.example.eduflow.data.local.entity.ProgramEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgramDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(program: ProgramEntity)

    @Query("SELECT * FROM programs WHERE departmentId = :deptId ORDER BY name ASC")
    fun getProgramsByDepartment(deptId: Int): Flow<List<ProgramEntity>>

    @Delete
    suspend fun delete(program: ProgramEntity)

    @Query("SELECT * FROM programs WHERE id = :id LIMIT 1")
    suspend fun getProgramById(id: Int): ProgramEntity?


}