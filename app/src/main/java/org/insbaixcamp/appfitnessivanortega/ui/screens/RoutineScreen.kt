package org.insbaixcamp.appfitnessivanortega.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.appfitnessivanortega.ui.theme.AppFitnessIvanOrtegaTheme

@Composable
fun RoutineScreen() {
    Column(Modifier.fillMaxWidth()) {
        Text("Routine")
        LazyColumn(Modifier.fillMaxWidth()) {

        }
        Button(onClick = { /*TODO*/ }, modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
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