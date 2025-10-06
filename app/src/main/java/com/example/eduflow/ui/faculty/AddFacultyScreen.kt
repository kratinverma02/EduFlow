@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.eduflow.ui.faculty

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun AddFacultyScreen(
    navController: NavController,
    departmentId: Int,
    programId: Int,
    viewModel: FacultyViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var workload by remember { mutableStateOf("") }
    var subjectExpertise by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF43C6AC), Color(0xFF191654))))
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Add Faculty", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        if (name.isNotBlank() && workload.isNotBlank()) {
                            viewModel.addFaculty(
                                name = name,
                                workload = workload.toInt(),
                                departmentId = departmentId,
                                programId = programId,
                                subjectExpertise = subjectExpertise
                            )
                            navController.popBackStack()
                        }
                    },
                    containerColor = Color(0xFF43C6AC)
                ) {
                    Icon(Icons.Default.Save, contentDescription = "Save Faculty", tint = Color.White)
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Faculty Name") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = workload,
                    onValueChange = { workload = it },
                    label = { Text("Max workload hours/week") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                OutlinedTextField(
                    value = subjectExpertise,
                    onValueChange = { subjectExpertise = it },
                    label = { Text("Subject Expertise") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }
    }
}
