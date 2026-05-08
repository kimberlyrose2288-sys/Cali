package com.example.cali.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cali.data.CourseRepository
import com.example.cali.data.FirestoreRepository

@Composable
fun CourseDetailsScreen(
    navController: NavController,
    courseId: String
) {

    val courses by CourseRepository.courses.collectAsState()

    val course = courses.find { it.id == courseId }

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { padding ->

        if (course != null) {

            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(24.dp)
            ) {

                Text(
                    text = course.title,
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Instructor: ${course.instructor}",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(course.description)

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        CourseRepository.enroll(course.id)
                        FirestoreRepository.saveEnrollment(course.id)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (course.isEnrolled)
                            "Already Enrolled"
                        else
                            "Enroll Now"
                    )
                }
            }
        }
    }
}