package com.example.cali.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.cali.viewmodel.OnboardingViewModel

@Composable
fun OnboardingScreen(
    navController: NavController,
    viewModel: OnboardingViewModel = viewModel()
) {
    val page by viewModel.currentPage.collectAsState()

    val titles = listOf(
        "Welcome!",
        "Learn Anytime",
        "Upgrade Your Skills"
    )

    val subtitles = listOf(
        "JOIN THE ADVENTURE",
        "ACCESS COURSES ANYWHERE",
        "BUILD YOUR FUTURE"
    )

    val descriptions = listOf(
        "Discover amazing online courses and start your journey with us today.",
        "Access your favorite courses anywhere, anytime, even offline.",
        "Start building your future today with our expert-led courses."
    )

    // Colors matching the aesthetic of the provided image
    val primaryColor = Color(0xFFE91E63) // Vivid Pink
    val secondaryColor = Color(0xFF880E4F) // Darker Pink/Purple
    val gradientColors = listOf(secondaryColor, primaryColor)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradientColors))
    ) {
        // Illustration Section (Visual representation of the image's style)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
        ) {
            // "Clouds" in the background
            CloudShape(
                Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = (-30).dp, y = 20.dp)
            )
            CloudShape(
                Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 40.dp, y = 50.dp)
            )

            // "Hot Air Balloons"
            HotAirBalloon(
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(x = (-40).dp, y = (-20).dp)
                    .size(80.dp)
            )
            
            HotAirBalloon(
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(x = 60.dp, y = 40.dp)
                    .size(50.dp)
            )
        }

        // White Content Card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.55f)
                .align(Alignment.BottomCenter),
            color = Color.White,
            shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp, vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = titles[page],
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = primaryColor
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = subtitles[page],
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = descriptions[page],
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = Color.DarkGray.copy(alpha = 0.8f),
                        lineHeight = 24.sp
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Pager Indicators
                    Row(
                        modifier = Modifier.padding(bottom = 32.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        repeat(3) { index ->
                            val active = index == page
                            val color = if (active) primaryColor else Color.LightGray
                            val width = if (active) 24.dp else 8.dp
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .height(8.dp)
                                    .width(width)
                                    .background(color, shape = CircleShape)
                            )
                        }
                    }

                    // Action Button
                    Button(
                        onClick = {
                            if (page < 2) {
                                viewModel.nextPage()
                            } else {
                                navController.navigate("signup") {
                                    popUpTo("onboarding") { inclusive = true }
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Text(
                            text = if (page < 2) "Next" else "Get Started",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HotAirBalloon(color: Color, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(color, shape = CircleShape)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .height(10.dp)
                .background(color, shape = RoundedCornerShape(2.dp))
        )
    }
}

@Composable
fun CloudShape(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(120.dp, 60.dp)
            .background(Color.White.copy(alpha = 0.3f), shape = RoundedCornerShape(30.dp))
    )
}
