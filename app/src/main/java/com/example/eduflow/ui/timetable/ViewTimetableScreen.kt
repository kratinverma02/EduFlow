package com.example.eduflow.ui.timetable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.eduflow.data.local.entity.FacultyEntity
import com.example.eduflow.data.local.entity.SubjectEntity
import com.example.eduflow.data.local.entity.TimetableSlotEntity

// Subject colors
private val subjectColors = listOf(
    Color(0xFFB3E5FC), Color(0xFFFFF9C4), Color(0xFFC8E6C9),
    Color(0xFFFFCCBC), Color(0xFFD1C4E9), Color(0xFFFFCDD2)
)
private fun getColorForSubject(subjectId: Int): Color = subjectColors[subjectId % subjectColors.size]

@Composable
fun TimetableSlotBox(
    slot: TimetableSlotEntity?,
    subjects: List<SubjectEntity>,
    faculties: List<FacultyEntity>,
    modifier: Modifier = Modifier
) {
    val subjectName = slot?.let { s -> subjects.find { it.id == s.subjectId }?.name } ?: "Free"
    val facultyName = slot?.let { s -> faculties.find { it.id == s.facultyId }?.name } ?: ""
    val backgroundColor = slot?.let { getColorForSubject(it.subjectId) } ?: Color.LightGray

    Box(
        modifier = modifier
            .border(1.dp, Color.White)
            .background(backgroundColor.copy(alpha = 0.9f))
            .padding(4.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(subjectName, fontSize = 14.sp, textAlign = TextAlign.Center, maxLines = 1)
            if (facultyName.isNotEmpty()) {
                Text(facultyName, fontSize = 12.sp, textAlign = TextAlign.Center, maxLines = 1)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewTimetableScreen(
    navController: NavController,
    sectionId: Int,
    viewModel: TimetableViewModel = hiltViewModel()
) {
    val timetableSlots by viewModel.slots.collectAsState()
    val subjects by viewModel.getAllSubjects().collectAsState(initial = emptyList())
    val faculties by viewModel.getAllFaculties().collectAsState(initial = emptyList())

    LaunchedEffect(sectionId) { viewModel.loadTimetable(sectionId) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF43C6AC), Color(0xFF191654)))
            )
            .padding(8.dp)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Timetable - Section $sectionId", color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            val verticalScroll = rememberScrollState()
            val horizontalScroll = rememberScrollState()

            Column(
                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(verticalScroll)
                    .horizontalScroll(horizontalScroll)
                    .background(Color.White.copy(alpha = 0.1f))
                    .padding(8.dp)
            ) {
                Row(modifier = Modifier.height(50.dp)) {
                    Box(modifier = Modifier.width(80.dp)) {}
                    for (hour in 0..5) {
                        Box(
                            modifier = Modifier
                                .width(120.dp)
                                .fillMaxHeight()
                                .border(1.dp, Color.White)
                                .background(Color(0xFFE0E0E0).copy(alpha = 0.8f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Hour ${hour + 1}", fontSize = 14.sp, textAlign = TextAlign.Center)
                        }
                    }
                }

                for (day in 0..5) {
                    Row(modifier = Modifier.height(80.dp)) {
                        Box(
                            modifier = Modifier
                                .width(80.dp)
                                .fillMaxHeight()
                                .border(1.dp, Color.White)
                                .background(Color(0xFFE0E0E0).copy(alpha = 0.8f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Day ${day + 1}", fontSize = 14.sp, textAlign = TextAlign.Center)
                        }

                        for (hour in 0..5) {
                            val slot = timetableSlots.find { it.dayOfWeek == day && it.hour == hour }
                            TimetableSlotBox(
                                slot = slot,
                                subjects = subjects,
                                faculties = faculties,
                                modifier = Modifier
                                    .width(120.dp)
                                    .fillMaxHeight()
                            )
                        }
                    }
                }
            }
        }
    }
}


