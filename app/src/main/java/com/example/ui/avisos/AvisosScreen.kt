package com.example.ui.avisos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pending
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.PrimaryColor
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.Task
import com.example.ui.ApiceViewModel

@Composable
fun AvisosScreen(innerPadding: PaddingValues, viewModel: ApiceViewModel) {
    var showDialog by remember { mutableStateOf(false) }
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            // Ad/Search bar as requested
            AdSearchBar()

            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Meus Avisos e Cobranças", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(tasks.size) { index ->
                    val task = tasks[index]
                    TaskCard(
                        title = "${task.subject} para ${task.targetName}",
                        status = task.status
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = { showDialog = true },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
            containerColor = PrimaryColor,
            contentColor = Color.White
        ) {
            Icon(Icons.Filled.Add, "Novo Aviso")
        }
    }

    if (showDialog) {
        CreateTaskDialog(
            onDismiss = { showDialog = false },
            onSave = { name, phone, subject -> 
                viewModel.addTask("COBRANCA", subject, name, phone)
                showDialog = false
            }
        )
    }
}

@Composable
fun AdSearchBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFF0F0F0))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo representation
        Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(PrimaryColor))
        Spacer(modifier = Modifier.width(8.dp))
        Text("Dica: Evite confrontos diretos!", Modifier.weight(1f), color = Color.Gray)
        Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color.White), contentAlignment = Alignment.Center) {
            Icon(Icons.Filled.Search, "Buscar")
        }
    }
}

@Composable
fun TaskCard(title: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (status == "SUCCESS") Icons.Filled.CheckCircle else Icons.Filled.Pending,
                contentDescription = null,
                tint = if (status == "SUCCESS") com.example.ui.theme.SecondaryColor else Color.Gray,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun CreateTaskDialog(onDismiss: () -> Unit, onSave: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Novo Aviso") },
        text = {
            Column {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome do Contato") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Telefone") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Assunto (Ex: R$50)") })
            }
        },
        confirmButton = {
            Button(onClick = { onSave(name, phone, subject) }) { Text("Criar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
