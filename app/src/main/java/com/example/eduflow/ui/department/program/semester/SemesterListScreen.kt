@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.eduflow.ui.department.program.semester

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.eduflow.data.local.entity.SemesterEntity

@Composable
fun SemesterListScreen(
    navController: NavController,
    programId: Int,
    viewModel: SemesterViewModel = hiltViewModel()
) {
    LaunchedEffect(programId) { viewModel.loadSemesters(programId) }
    val semesters by viewModel.semesters.collectAsState(initial = emptyList())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF43C6AC), Color(0xFF191654))))
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Semesters", color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("add_semester/$programId") },
                    shape = RoundedCornerShape(16.dp)) {
                    Icon(Icons.Default.Add, contentDescription = "Add Semester")
                }
            }
        ) { padding ->
            LazyColumn(
                contentPadding = padding,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                items(semesters) { sem: SemesterEntity ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navController.navigate("sections/${sem.id}") },
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Semester ${sem.number}", style = MaterialTheme.typography.headlineSmall)
                        }
                    }
                }
            }
        }
    }
}
