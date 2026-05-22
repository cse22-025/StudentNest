package screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// Purple color for StudentNest theme
val PurpleDark = Color(0xFF1a0533)
val PurpleMain = Color(0xFF6c3fc7)
val PurpleLight = Color(0xFF9b6de8)
val TextGrey = Color(0xFFc4b5d4)

@Composable
fun SplashScreen(onNavigateToLogin: () -> Unit) {

    // Auto navigate to login after 3 seconds
    LaunchedEffect(Unit) {
        delay(3000)
        onNavigateToLogin()
    }

    // Full screen dark purple background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PurpleDark),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // App logo placeholder
            Text(
                text = "🏠",
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // App name
            Text(
                text = "StudentNest",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Tagline
            Text(
                text = "Find your perfect and affordable",
                fontSize = 14.sp,
                color = TextGrey
            )
            Text(
                text = "nest for your uni life",
                fontSize = 14.sp,
                color = TextGrey
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Loading text
            Text(
                text = "Loading...",
                fontSize = 12.sp,
                color = PurpleLight
            )
        }
    }
}