package com.example.eduflow.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "programs",
    foreignKeys = [
        ForeignKey(
            entity = DepartmentEntity::class,
            parentColumns = ["id"],
            childColumns = ["departmentId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class ProgramEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val departmentId: Int,
    val name: String,
    val description: String? = null
)