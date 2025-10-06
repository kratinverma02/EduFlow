@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.eduflow.ui.subject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun SubjectListScreen(
    navController: NavController,
    departmentId: Int,
    programId: Int,
    viewModel: SubjectViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) { viewModel.loadSubjects(departmentId, programId) }
    val subjects by viewModel.subjects.collectAsState(initial = emptyList())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF43C6AC), Color(0xFF191654))
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Subjects", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate(Routes.addSubject(departmentId, programId)) },
                    containerColor = Color(0xFF43C6AC)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Subject", tint = Color.White)
                }
            }
        ) { padding ->
            LazyColumn(
                contentPadding = padding,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                items(subjects) { subject ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("${subject.subjectId}: ${subject.name}", style = MaterialTheme.typography.titleMedium)
                            Text("Lectures/week: ${subject.lectureHoursPerWeek}")
                            if (subject.labHoursPerWeek > 0) {
                                Text("Labs/week: ${subject.labHoursPerWeek}")
                            }
                        }
                    }
                }
            }
        }
    }
}
