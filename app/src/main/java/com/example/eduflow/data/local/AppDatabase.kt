package com.example.eduflow.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.eduflow.data.local.dao.DepartmentDao
import com.example.eduflow.data.local.dao.FacultyDao
import com.example.eduflow.data.local.dao.ProgramDao
import com.example.eduflow.data.local.dao.SectionDao
import com.example.eduflow.data.local.dao.SemesterDao
import com.example.eduflow.data.local.dao.SubjectDao
import com.example.eduflow.data.local.dao.TimetableDao
import com.example.eduflow.data.local.entity.DepartmentEntity
import com.example.eduflow.data.local.entity.FacultyEntity
import com.example.eduflow.data.local.entity.ProgramEntity
import com.example.eduflow.data.local.entity.SectionEntity
import com.example.eduflow.data.local.entity.SemesterEntity
import com.example.eduflow.data.local.entity.SubjectEntity
import com.example.eduflow.data.local.entity.TimetableSlotEntity

@Database(
    entities = [
        DepartmentEntity::class,
        ProgramEntity::class,
        SemesterEntity::class,
        SectionEntity::class,
        FacultyEntity::class,
        SubjectEntity::class,
        TimetableSlotEntity::class
               ],
    version = 6,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun departmentDao(): DepartmentDao
    abstract fun programDao(): ProgramDao
    abstract fun semesterDao(): SemesterDao
    abstract fun sectionDao(): SectionDao
    abstract fun facultyDao(): FacultyDao
    abstract fun subjectDao(): SubjectDao
    abstract fun timetableDao(): TimetableDao
}