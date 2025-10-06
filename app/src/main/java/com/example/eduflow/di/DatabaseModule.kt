package com.example.eduflow.di

import android.app.Application
import androidx.room.Room
import com.example.eduflow.data.local.AppDatabase
import com.example.eduflow.data.local.dao.DepartmentDao
import com.example.eduflow.data.local.dao.FacultyDao
import com.example.eduflow.data.local.dao.ProgramDao
import com.example.eduflow.data.local.dao.SectionDao
import com.example.eduflow.data.local.dao.SemesterDao
import com.example.eduflow.data.local.dao.SubjectDao
import com.example.eduflow.data.local.dao.TimetableDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase =
        Room.databaseBuilder(app, AppDatabase::class.java, "eduflow_db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideDepartmentDao(db: AppDatabase): DepartmentDao = db.departmentDao()

    @Provides
    fun provideProgramDao(db: AppDatabase): ProgramDao =
        db.programDao()

    @Provides
    fun provideSemesterDao(db: AppDatabase): SemesterDao =
        db.semesterDao()

    @Provides
    fun provideSectionDao(db: AppDatabase): SectionDao =
        db.sectionDao()

    @Provides
    fun provideFacultyDao(db: AppDatabase): FacultyDao =
        db.facultyDao()

    @Provides
    fun provideSubjectDao(db: AppDatabase): SubjectDao =
        db.subjectDao()

    @Provides
    fun provideTimetableDao(db: AppDatabase): TimetableDao =
        db.timetableDao()

}