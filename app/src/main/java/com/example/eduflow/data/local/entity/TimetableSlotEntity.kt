package com.example.eduflow.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.ForeignKey.Companion.CASCADE
import androidx.room.PrimaryKey

@Entity(
    tableName = "timetable_slots",
    foreignKeys = [
        ForeignKey(entity = SectionEntity::class, parentColumns = ["id"], childColumns = ["sectionId"], onDelete = CASCADE),
        ForeignKey(entity = SubjectEntity::class, parentColumns = ["id"], childColumns = ["subjectId"], onDelete = CASCADE),
        ForeignKey(entity = FacultyEntity::class, parentColumns = ["id"], childColumns = ["facultyId"], onDelete = CASCADE)
    ]
)
data class TimetableSlotEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sectionId: Int,
    val subjectId: Int,
    val facultyId: Int,
    val dayOfWeek: Int,   // 0=Mon … 6=Sun
    val hour: Int         // lecture period (0=9AM, 1=10AM, etc.)
)