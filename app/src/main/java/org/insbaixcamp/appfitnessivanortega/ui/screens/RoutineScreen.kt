package org.insbaixcamp.appfitnessivanortega.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.appfitnessivanortega.ui.theme.AppFitnessIvanOrtegaTheme

@Composable
fun RoutineScreen(
    onAddRoutineClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
        ) {
        Text(
            text = "Les meves Rutines",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            // Llista de rutines guardades
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onAddRoutineClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Afegir Rutina")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview() {
    AppFitnessIvanOrtegaTheme {
        RoutineScreen()
    }
}