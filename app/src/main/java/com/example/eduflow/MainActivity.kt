package com.example.eduflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.eduflow.ui.auth.LoginScreen
import com.example.eduflow.ui.auth.RegisterScreen
import com.example.eduflow.ui.dashboard.DashboardScreen
import com.example.eduflow.ui.department.*
import com.example.eduflow.ui.department.program.*
import com.example.eduflow.ui.department.program.semester.*
import com.example.eduflow.ui.department.program.semester.section.AddSectionScreen
import com.example.eduflow.ui.department.program.semester.section.SectionListScreen
import com.example.eduflow.ui.faculty.*
import com.example.eduflow.ui.geneticalgorithm.GenerateTimetableScreen
import com.example.eduflow.ui.subject.*
import com.example.eduflow.ui.theme.EduFlowTheme
import com.example.eduflow.ui.timetable.ViewTimetableScreen
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EduFlowTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = Routes.Login) {

                    // Auth
                    composable(Routes.Register) { RegisterScreen(navController) }
                    composable(Routes.Login) { LoginScreen(navController, googleSignInClient) }

                    // Dashboard
                    composable(Routes.Dashboard) { DashboardScreen(navController) }

                    // Department
                    composable(Routes.Departments) { DepartmentListScreen(navController) }
                    composable(Routes.AddDepartment) { AddDepartmentScreen(navController) }

                    // Program
                    composable(
                        route = "programs/{deptId}",
                        arguments = listOf(navArgument("deptId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val deptId = backStackEntry.arguments?.getInt("deptId") ?: 0
                        ProgramListScreen(navController, deptId)
                    }
                    composable(
                        route = "add_program/{deptId}",
                        arguments = listOf(navArgument("deptId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val deptId = backStackEntry.arguments?.getInt("deptId") ?: 0
                        AddProgramScreen(navController, deptId)
                    }

                    // Semester
                    composable(
                        route = "semesters/{programId}",
                        arguments = listOf(navArgument("programId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val programId = backStackEntry.arguments?.getInt("programId") ?: 0
                        SemesterListScreen(navController, programId)
                    }
                    composable(
                        route = "add_semester/{programId}",
                        arguments = listOf(navArgument("programId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val programId = backStackEntry.arguments?.getInt("programId") ?: 0
                        AddSemesterScreen(navController, programId)
                    }

                    // Section
                    composable(
                        route = "sections/{semesterId}",
                        arguments = listOf(navArgument("semesterId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val semesterId = backStackEntry.arguments?.getInt("semesterId") ?: 0
                        SectionListScreen(navController, semesterId)
                    }
                    composable(
                        route = "add_section/{semesterId}",
                        arguments = listOf(navArgument("semesterId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val semesterId = backStackEntry.arguments?.getInt("semesterId") ?: 0
                        AddSectionScreen(navController, semesterId)
                    }

                    composable(
                        route = "faculty/{deptId}/{programId}",
                        arguments = listOf(
                            navArgument("deptId") { type = NavType.IntType },
                            navArgument("programId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val deptId = backStackEntry.arguments?.getInt("deptId") ?: 0
                        val programId = backStackEntry.arguments?.getInt("programId") ?: 0

                        FacultyListScreen(
                            navController = navController,
                            departmentId = deptId,
                            programId = programId
                            // ✅ Hilt will provide the ViewModel inside the composable
                        )
                    }

// Add Faculty
                    composable(
                        route = "add_faculty/{departmentId}/{programId}",
                        arguments = listOf(
                            navArgument("departmentId") { type = NavType.IntType },
                            navArgument("programId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val departmentId = backStackEntry.arguments?.getInt("departmentId") ?: 0
                        val programId = backStackEntry.arguments?.getInt("programId") ?: 0

                        AddFacultyScreen(
                            navController = navController,
                            departmentId = departmentId,
                            programId = programId
                            // ✅ ViewModel is provided via Hilt automatically
                        )
                    }

                    // Subject list
                    composable(
                        route = "subjects/{departmentId}/{programId}",
                        arguments = listOf(
                            navArgument("departmentId") { type = NavType.IntType },
                            navArgument("programId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val departmentId = backStackEntry.arguments?.getInt("departmentId") ?: 0
                        val programId = backStackEntry.arguments?.getInt("programId") ?: 0
                        SubjectListScreen(navController, departmentId, programId)
                    }

                    composable(
                        route = "add_subject/{departmentId}/{programId}",
                        arguments = listOf(
                            navArgument("departmentId") { type = NavType.IntType },
                            navArgument("programId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val departmentId = backStackEntry.arguments?.getInt("departmentId") ?: 0
                        val programId = backStackEntry.arguments?.getInt("programId") ?: 0

                        AddSubjectScreen(
                            navController = navController,
                            departmentId = departmentId,
                            programId = programId
                            // ✅ Hilt provides the ViewModel automatically inside the composable
                        )
                    }

                    // Timetable: Generate
                    composable(
                        route = "generate_timetable/{sectionId}",
                        arguments = listOf(navArgument("sectionId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val sectionId = backStackEntry.arguments?.getInt("sectionId") ?: 0

                        GenerateTimetableScreen(
                            navController = navController,
                            sectionId = sectionId,
                            // ✅ ViewModel injected automatically via hiltViewModel()
                        )
                    }

                    // Timetable: View
                    composable(
                        route = "view_timetable/{sectionId}",
                        arguments = listOf(navArgument("sectionId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val sectionId = backStackEntry.arguments?.getInt("sectionId") ?: 0
                        ViewTimetableScreen(navController, sectionId)
                    }
                }
            }
        }
    }
}
