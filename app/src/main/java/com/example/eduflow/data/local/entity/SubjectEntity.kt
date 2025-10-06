package com.example.eduflow.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectId: String,          // e.g., "CS101"
    val name: String,               // e.g., "Data Structures"
    val lectureHoursPerWeek: Int,
    val labHoursPerWeek: Int = 0,
    val departmentId: Int,          // new: link to Department
    val programId: Int              // new: link to Program
)
