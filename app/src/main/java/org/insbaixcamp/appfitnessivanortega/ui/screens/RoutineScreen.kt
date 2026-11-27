package org.insbaixcamp.appfitnessivanortega.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import org.insbaixcamp.appfitnessivanortega.ui.theme.AppFitnessIvanOrtegaTheme

@Composable
fun RoutineScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Rutina (Pròximament)", fontSize = 20.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview() {
    AppFitnessIvanOrtegaTheme {
        RoutineScreen()
    }
}