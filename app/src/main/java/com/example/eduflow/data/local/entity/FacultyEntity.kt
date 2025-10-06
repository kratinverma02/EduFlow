package com.example.eduflow.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

// Note: keep tableName "faculty" to avoid renaming unless you want a migration.
@Entity(tableName = "faculty")
data class FacultyEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val subjectExpertise: String = "",
    val workload: Int = 12,              // number of lecture slots/week (default)
    val availableSlots: String = "",     // CSV/JSON representation
    val departmentId: Int,               // new: link to Department
    val programId: Int                   // new: link to Program
)
