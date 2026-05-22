package screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ChatScreen() {
    var textInput by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf(
        "Hello! Is the single room in Broadhurst still available?" to true,
        "Yes it is! When would you like to come inspect it?" to false
    )}

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("Landlord Chat", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(bottom = 16.dp))

            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(messages) { msg ->
                    val isUser = msg.second
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                    ) {
                        Text(
                            text = msg.first,
                            color = Color.White,
                            modifier = Modifier
                                .background(if (isUser) Color(0xFF007AFF) else Color.DarkGray, shape = RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        )
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(value = textInput, onValueChange = { textInput = it }, placeholder = { Text("Type message...") }, modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (textInput.isNotBlank()) {
                        messages.add(textInput to true)
                        textInput = ""
                    }
                }) {
                    Text("Send")
                }
            }
        }
    }