package com.example.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ui.theme.PrimaryColor

import com.example.ui.ApiceViewModel
import com.example.data.generateChatResponse
import kotlinx.coroutines.launch

data class ChatMessage(val text: String, val isFromMe: Boolean)

@Composable
fun ChatScreen(innerPadding: PaddingValues, viewModel: ApiceViewModel) {
    var text by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf(ChatMessage("Olá! Esta é uma mensagem automática do Ápice. Como posso mediar sua situação hoje?", false))) }
    val coroutineScope = rememberCoroutineScope()
    
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPadding).background(Color(0xFFF9F9F9))
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f).padding(16.dp),
            reverseLayout = true
        ) {
            items(messages.reversed().size) { index ->
                val msg = messages.reversed()[index]
                ChatBubble(text = msg.text, isFromMe = msg.isFromMe)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Digite sua mensagem...") },
                shape = RoundedCornerShape(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = { 
                    if (text.isNotBlank()) {
                        val userMsg = text
                        messages = messages + ChatMessage(userMsg, true)
                        text = ""
                        coroutineScope.launch {
                            val botResponse = generateChatResponse(userMsg)
                            messages = messages + ChatMessage(botResponse, false)
                        }
                    }
                },
                modifier = Modifier.background(PrimaryColor, RoundedCornerShape(24.dp))
            ) {
                Icon(Icons.Filled.Send, "Enviar", tint = Color.White)
            }
        }
    }
}

@Composable
fun ChatBubble(text: String, isFromMe: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isFromMe) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .padding(8.dp)
                .clip(RoundedCornerShape(bottomStart = 16.dp, topEnd = 16.dp, topStart = if (isFromMe) 16.dp else 0.dp, bottomEnd = if (isFromMe) 0.dp else 16.dp))
                .background(if (isFromMe) PrimaryColor else Color.White)
                .padding(16.dp)
        ) {
            Text(text, color = if (isFromMe) Color.White else Color.Black)
        }
    }
}
