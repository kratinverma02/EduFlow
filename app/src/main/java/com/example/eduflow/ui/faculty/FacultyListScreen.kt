@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.eduflow.ui.faculty

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun FacultyListScreen(
    navController: NavController,
    departmentId: Int,
    programId: Int,
    viewModel: FacultyViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) { viewModel.loadFaculties(departmentId, programId) }
    val faculties by viewModel.faculties.collectAsState(initial = emptyList())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF43C6AC), Color(0xFF191654))))
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Faculty", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate("add_faculty/$departmentId/$programId") },
                    containerColor = Color(0xFF43C6AC)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Faculty", tint = Color.White)
                }
            }
        ) { padding ->
            LazyColumn(
                contentPadding = padding,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                itemsIndexed(faculties) { index, faculty ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("${index + 1}. ${faculty.name}", style = MaterialTheme.typography.titleMedium)
                            Text("Max workload: ${faculty.workload} hours/week")
                            Text("Expertise: ${faculty.subjectExpertise}")
                        }
                    }
                }
            }
        }
    }
}
