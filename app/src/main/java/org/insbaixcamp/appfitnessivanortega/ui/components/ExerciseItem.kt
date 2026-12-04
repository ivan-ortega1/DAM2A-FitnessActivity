package org.insbaixcamp.appfitnessivanortega.ui.components

import android.R.attr.opacity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.insbaixcamp.appfitnessivanortega.R
import org.insbaixcamp.appfitnessivanortega.model.Exercise

@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Row() {
            AsyncImage(
                model = exercise.gifUrl,
                contentDescription = exercise.name,
                contentScale = ContentScale.Crop,
                error = painterResource(R.drawable.ic_launcher_foreground),
                modifier = Modifier
                    .width(70.dp)
                    .height(70.dp)
            )
            // Imatge
            Column() {
                Text(exercise.name.replaceFirstChar { it.uppercase() }, modifier = Modifier.padding(start = 10.dp, top = 5.dp), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(exercise.bodyParts.joinToString(separator = ", "), modifier = Modifier.padding(horizontal = 10.dp), color = androidx.compose.ui.graphics.Color.DarkGray, fontSize = 14.sp)
                // Text(exercise.equipments.joinToString(separator = ", "), modifier = Modifier.padding(horizontal = 16.dp), color = androidx.compose.ui.graphics.Color.LightGray)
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