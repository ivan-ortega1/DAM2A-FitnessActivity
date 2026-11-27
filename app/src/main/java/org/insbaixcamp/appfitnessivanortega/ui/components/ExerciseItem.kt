package org.insbaixcamp.appfitnessivanortega.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.insbaixcamp.appfitnessivanortega.model.Exercise

@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Row() {



            AsyncImage(model = exercise.gifUrl,
                contentDescription = exercise.name)
            // Imatge
            Column() {
                Text(exercise.name.capitalize(), modifier = Modifier.padding(horizontal = 16.dp), fontStyle = FontStyle.Italic)
                Text(exercise.bodyParts.joinToString(), modifier = Modifier.padding(horizontal = 16.dp))
                Text(exercise.equipments.joinToString())
                // Text(exercise.targetMuscles.joinToString())
                // Text(exercise.instructions.joinToString())
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciseItemPreview(){
    val exercise = Exercise(
        exerciseId = "1",
        name = "Exercise 1",
        gifUrl = "https://example.com/gif1.gif",
        bodyParts = listOf("Body Part 1", "Body Part 2"),
        equipments = listOf("Equipment 1", "Equipment 2"),
        targetMuscles = listOf("Target Muscle 1", "Target Muscle 2"),
        instructions = listOf("Instruction 1", "Instruction 2")
    )
    ExerciseItem(exercise)
}