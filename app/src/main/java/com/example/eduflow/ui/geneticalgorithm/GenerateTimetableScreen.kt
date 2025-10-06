package com.example.eduflow.ui.geneticalgorithm

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.eduflow.data.local.entity.FacultyEntity
import com.example.eduflow.data.local.entity.SubjectEntity
import com.example.eduflow.data.local.entity.TimetableSlotEntity
import com.example.eduflow.ui.timetable.TimetableSlotBox
import com.example.eduflow.ui.timetable.TimetableViewModel
import com.example.eduflow.utils.TimetableExporter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenerateTimetableScreen(
    navController: NavController,
    sectionId: Int,
    viewModel: TimetableViewModel = hiltViewModel()
) {
    val timetableSlots by viewModel.slots.collectAsState()
    val subjects by viewModel.getAllSubjects().collectAsState(initial = emptyList())
    val faculties by viewModel.getAllFaculties().collectAsState(initial = emptyList())
    val isGenerating by viewModel.isGenerating.collectAsState()
    val context = LocalContext.current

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
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                if (isGenerating) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                }

                // Timetable grid with scroll
                val verticalScroll = rememberScrollState()
                val horizontalScroll = rememberScrollState()
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(verticalScroll)
                        .horizontalScroll(horizontalScroll)
                        .background(Color.White.copy(alpha = 0.1f))
                        .padding(8.dp)
                ) {
                    // Define hour timings
                    val hourTimings = listOf(
                        "9:00 AM-10:00 AM",
                        "10:00 AM-11:00 AM",
                        "11:00 AM-12:00 AM",
                        "12:00 PM-1:00 PM", // Lunch
                        "1:00 PM-2:00 PM",
                        "2:00 PM-3:00 PM"
                    )

                    // Header row with timings
                    Row(modifier = Modifier.height(50.dp)) {
                        Box(modifier = Modifier.width(80.dp)) {} // Empty corner for Day labels
                        for (hour in 0..5) {
                            Box(
                                modifier = Modifier
                                    .width(120.dp)
                                    .fillMaxHeight()
                                    .border(1.dp, Color.White)
                                    .background(Color(0xFFE0E0E0).copy(alpha = 0.8f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(hourTimings[hour], fontSize = 12.sp, textAlign = TextAlign.Center)
                            }
                        }
                    }

                    // Define weekdays
                    val weekdays = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday","Saturday")

                    // Days and slots
                    for (day in 0..5) {
                        Row(modifier = Modifier.height(80.dp)) {
                            // Day label
                            Box(
                                modifier = Modifier
                                    .width(80.dp)
                                    .fillMaxHeight()
                                    .border(1.dp, Color.White)
                                    .background(Color(0xFFE0E0E0).copy(alpha = 0.8f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    weekdays[day], // use weekday name
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Center
                                )
                            }

                            for (hour in 0..5) {
                                if (hour == 3) { // Hour 4 -> Lunch
                                    Box(
                                        modifier = Modifier
                                            .width(120.dp)
                                            .fillMaxHeight()
                                            .border(1.dp, Color.White)
                                            .background(Color(0xFFFFF176).copy(alpha = 0.9f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("Lunch", fontSize = 14.sp, textAlign = TextAlign.Center)
                                    }
                                } else {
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

                // Generate & Export buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Button(onClick = { viewModel.generateTimetable(sectionId) }) {
                        Text("Generate")
                    }
                    Spacer(Modifier.width(16.dp))
                    Button(onClick = { TimetableExporter.exportToCsv(context, timetableSlots, sectionId) }) {
                        Text("Export CSV")
                    }
                    Spacer(Modifier.width(16.dp))
                    Button(onClick = { TimetableExporter.exportToPdf(context, timetableSlots, sectionId) }) {
                        Text("Export PDF")
                    }
                }
            }
        }
    }
}
