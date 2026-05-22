package screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Composable
fun PaymentScreen(onPaymentComplete: () -> Unit) {
    var isPaid by remember { mutableStateOf(false) }
    val receiptNo = remember { "REC-${Random.nextInt(100000, 999999)}" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!isPaid) {
            Text("Secure Deposit Payment", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Amount Due: P3,500.00", fontSize = 20.sp, color = Color.White)
            Spacer(modifier = Modifier.height(40.dp))
            Button(onClick = { isPaid = true }, modifier = Modifier.fillMaxWidth()) {
                Text("Simulate Payment Confirmation")
            }
        } else {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Payment Successful!", fontSize = 22.sp, color = Color.Green, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Receipt Number: $receiptNo", fontSize = 16.sp)
                    Text("Deposit Amount: P3,500.00", fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onPaymentComplete) {
                        Text("Return to Home")
                    }
                }
            }
        }
    }
}