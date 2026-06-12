package com.example.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R

@Composable
fun ProfileScreen(innerPadding: PaddingValues) {
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            IconButton(onClick = {}) { Icon(Icons.Filled.Settings, "Configurações") }
        }
        
        // This references the generated mascot if needed, otherwise fallback or dynamic load
        Box(
            modifier = Modifier.size(120.dp).clip(CircleShape)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text("Meu Perfil", style = MaterialTheme.typography.headlineMedium)
        Text("Introvertido Nível 5", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = { /* Login with Google */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar com Google")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text("Ajustes de personalização estarão disponíveis para o Avatar 3D no lançamento.")
    }
}
