package com.example.eduflow.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "semesters",
    foreignKeys = [
        ForeignKey(
            entity = ProgramEntity::class,
            parentColumns = ["id"],
            childColumns = ["programId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class SemesterEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val programId: Int,
    val number: Int // e.g. 1, 2, 3, ...
)