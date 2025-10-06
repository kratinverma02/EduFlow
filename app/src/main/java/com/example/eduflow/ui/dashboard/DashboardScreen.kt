@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.eduflow.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.eduflow.data.local.entity.*

@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val departments by viewModel.departments.collectAsState()
    val programs by viewModel.programs.collectAsState()
    val semesters by viewModel.semesters.collectAsState()
    val sections by viewModel.sections.collectAsState()

    val selectedDept by viewModel.selectedDepartment.collectAsState()
    val selectedProg by viewModel.selectedProgram.collectAsState()
    val selectedSem by viewModel.selectedSemester.collectAsState()
    val selectedSec by viewModel.selectedSection.collectAsState()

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
                    title = { Text("EduFlow Dashboard", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent
                    )
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 🔹 Navigation section
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
                    elevation = CardDefaults.cardElevation(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Navigation", style = MaterialTheme.typography.titleLarge)

                        Button(
                            onClick = { navController.navigate("departments") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Apartment, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Departments")
                        }

                        Button(
                            onClick = {
                                val deptId = selectedDept?.id
                                val progId = selectedProg?.id
                                if (deptId != null && progId != null) {
                                    navController.navigate(Routes.facultyList(deptId, progId))
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            enabled = selectedDept != null && selectedProg != null
                        ) {
                            Icon(Icons.Default.List, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Faculty")
                        }

                        Button(
                            onClick = {
                                val deptId = selectedDept?.id
                                val progId = selectedProg?.id
                                if (deptId != null && progId != null) {
                                    navController.navigate("subjects/$deptId/$progId")
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            enabled = selectedDept != null && selectedProg != null
                        ) {
                            Icon(Icons.Default.School, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Subjects")
                        }
                    }
                }

                // 🔹 Timetable filters
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
                    elevation = CardDefaults.cardElevation(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Generate / View Timetable", style = MaterialTheme.typography.titleLarge)

                        EntityDropdown(
                            label = "Department",
                            items = departments,
                            selected = selectedDept,
                            display = { it.name },
                            onSelect = { viewModel.onDepartmentSelected(it) },
                            onClear = { viewModel.onDepartmentSelected(null) }
                        )

                        EntityDropdown(
                            label = "Program",
                            items = programs,
                            selected = selectedProg,
                            display = { it.name },
                            onSelect = { viewModel.onProgramSelected(it) },
                            onClear = { viewModel.onProgramSelected(null) }
                        )

                        EntityDropdown(
                            label = "Semester",
                            items = semesters,
                            selected = selectedSem,
                            display = { "Sem ${it.number}" },
                            onSelect = { viewModel.onSemesterSelected(it) },
                            onClear = { viewModel.onSemesterSelected(null) }
                        )

                        EntityDropdown(
                            label = "Section",
                            items = sections,
                            selected = selectedSec,
                            display = { it.name },
                            onSelect = { viewModel.onSectionSelected(it) },
                            onClear = { viewModel.onSectionSelected(null) }
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Button(
                                onClick = {
                                    val secId = viewModel.getSelectedSectionId()
                                    if (secId != null) navController.navigate(Routes.generateTimetable(secId))
                                },
                                enabled = selectedSec != null,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Timeline, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Generate Timetable")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun <T> EntityDropdown(
    label: String,
    items: List<T>,
    selected: T?,
    display: (T) -> String,
    onSelect: (T) -> Unit,
    onClear: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(text = label, style = MaterialTheme.typography.labelLarge)
        Spacer(modifier = Modifier.height(4.dp))

        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = selected?.let { display(it) } ?: "Select $label")
        }

        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text("None") },
                onClick = {
                    onClear()
                    expanded = false
                }
            )
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(display(item)) },
                    onClick = {
                        onSelect(item)
                        expanded = false
                    }
                )
            }
        }
    }
}
