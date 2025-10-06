@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.eduflow.ui.subject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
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
fun AddSubjectScreen(
    navController: NavController,
    departmentId: Int,
    programId: Int,
    viewModel: SubjectViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var lecturesPerWeek by remember { mutableStateOf("") }
    var labsPerWeek by remember { mutableStateOf("") }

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
                    title = { Text("Add Subject", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        if (name.isNotBlank() && lecturesPerWeek.isNotBlank()) {
                            viewModel.addSubject(
                                subjectId = "", // Room auto-generates primary key
                                name = name,
                                lectureHoursPerWeek = lecturesPerWeek.toInt(),
                                labHoursPerWeek = labsPerWeek.toIntOrNull() ?: 0,
                                departmentId = departmentId,
                                programId = programId
                            )
                            navController.popBackStack()
                        }
                    },
                    containerColor = Color(0xFF43C6AC)
                ) {
                    Icon(Icons.Default.Save, contentDescription = "Save Subject", tint = Color.White)
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Subject Name") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = lecturesPerWeek,
                    onValueChange = { lecturesPerWeek = it },
                    label = { Text("Lectures per week") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                OutlinedTextField(
                    value = labsPerWeek,
                    onValueChange = { labsPerWeek = it },
                    label = { Text("Labs per week") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
            }
        }
    }
}
