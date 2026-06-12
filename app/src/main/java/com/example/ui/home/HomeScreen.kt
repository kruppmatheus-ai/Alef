package com.example.ui.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PrimaryColor
import com.example.ui.theme.SecondaryColor
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.ApiceViewModel

@Composable
fun HomeScreen(innerPadding: PaddingValues, viewModel: ApiceViewModel) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    val completedTasksCount = tasks.count { it.status == "SUCCESS" }
    val totalBricks = 16
    val completionRate = if (totalBricks > 0) completedTasksCount.toFloat() / totalBricks.toFloat() else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top bar for Streak (Frequência)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.LocalFireDepartment, contentDescription = "Frequência", tint = Color(0xFFFF9600))
            Spacer(modifier = Modifier.width(4.dp))
            Text("14 dias", fontWeight = FontWeight.Bold, color = Color(0xFFFF9600))
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Complete tarefas para pintar sua casinha!",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Visual representation of the house with bricks
        HouseCanvas(
            modifier = Modifier
                .size(200.dp)
                .background(Color(0xFFE5E5E5), RoundedCornerShape(16.dp)),
            completionRate = completionRate
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { /* Navigate to tasks */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SecondaryColor),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("IR PARA OS AVISOS", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
fun HouseCanvas(modifier: Modifier = Modifier, completionRate: Float) {
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height

        // Draw roof
        val roofColor = if (completionRate > 0.8f) PrimaryColor else Color.Gray
        drawPath(
            path = androidx.compose.ui.graphics.Path().apply {
                moveTo(width / 2, 20f)
                lineTo(20f, height * 0.4f)
                lineTo(width - 20f, height * 0.4f)
                close()
            },
            color = roofColor
        )

        // Draw walls (bricks) based on completion
        val brickWidth = (width - 60f) / 4
        val brickHeight = (height * 0.5f) / 4

        for (row in 0 until 4) {
            for (col in 0 until 4) {
                // Determine if this brick should be colored
                val isCompleted = (row * 4 + col) / 16f < completionRate
                drawRect(
                    color = if (isCompleted) SecondaryColor else Color.LightGray,
                    topLeft = Offset(30f + col * brickWidth, height * 0.4f + row * brickHeight),
                    size = Size(brickWidth - 4f, brickHeight - 4f)
                )
            }
        }
    }
}
