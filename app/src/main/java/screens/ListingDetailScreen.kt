package screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ListingDetailScreen(
    onNavigateToPayment: () -> Unit,
    onNavigateToChat: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("Premium Single Room", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text("P3,500 / Month", fontSize = 20.sp, color = Color.Green, fontWeight = FontWeight.Medium)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Location:", fontWeight = FontWeight.Bold, color = Color.White)
        Text("Broadhurst, Gaborone (Near BAC Campus)", color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Amenities:", fontWeight = FontWeight.Bold, color = Color.White)
        Text("• High-speed Wi-Fi Included\n• 24/7 Secure Access Gate\n• Fully Furnished Kitchen Share\n• Study Desk & Wardrobe", color = Color.Gray)

        Spacer(modifier = Modifier.weight(1.0f))

        Button(onClick = onNavigateToPayment, modifier = Modifier.fillMaxWidth()) {
            Text("Pay Deposit & Reserve Room")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onNavigateToChat,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Text("Chat with Landlord", color = Color.White)
        }
    }
}