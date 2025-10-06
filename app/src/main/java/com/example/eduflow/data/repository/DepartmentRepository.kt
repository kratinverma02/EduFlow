package com.example.eduflow.data.repository

import com.example.eduflow.data.local.dao.DepartmentDao
import com.example.eduflow.data.local.entity.DepartmentEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DepartmentRepository @Inject constructor(
    private val dao: DepartmentDao
) {
    fun getAllDepartments(): Flow<List<DepartmentEntity>> = dao.getAllDepartments()

    suspend fun getDepartmentById(id: Int): DepartmentEntity? = dao.getDepartmentById(id)

    suspend fun insertDepartment(department: DepartmentEntity) = dao.insert(department)

    suspend fun updateDepartment(department: DepartmentEntity) = dao.update(department)

    suspend fun deleteDepartment(department: DepartmentEntity) = dao.delete(department)
}