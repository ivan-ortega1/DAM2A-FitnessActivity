package org.insbaixcamp.appfitnessivanortega.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import org.insbaixcamp.appfitnessivanortega.R
import org.insbaixcamp.appfitnessivanortega.model.Exercise
import org.insbaixcamp.appfitnessivanortega.model.RoutineExercise
import org.insbaixcamp.appfitnessivanortega.ui.theme.AppFitnessIvanOrtegaTheme
import org.insbaixcamp.appfitnessivanortega.vm.ExerciseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditRoutineScreen(
    exerciseViewModel: ExerciseViewModel = if (LocalInspectionMode.current) remember { ExerciseViewModel() } else viewModel(),
    onSaved: () -> Unit = {},
    onCancel: () -> Unit = {}
) {
    val context = LocalContext.current
    var nomRutina by remember { mutableStateOf("") }
    val addedRoutineExercises = remember { mutableStateListOf<RoutineExercise>() }
    var selectedExerciseForDialog by remember { mutableStateOf<Exercise?>(null) }
    var cercaTmp by remember { mutableStateOf("") }
    var isSaving by remember { mutableStateOf(false) }

    val exercises = exerciseViewModel.exercises.filter {
        it.name.contains(cercaTmp, ignoreCase = true)
    }

    val listState = rememberLazyListState()
    val nearEnd by remember(listState, exerciseViewModel) {
        derivedStateOf {
            val last = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            val total = exerciseViewModel.exercises.size
            total > 0 && last >= 0 && last >= (total - 6)
        }
    }

    LaunchedEffect(nearEnd, exerciseViewModel.exercises.size, exerciseViewModel.isLoading, exerciseViewModel.error) {
        if (nearEnd && !exerciseViewModel.isLoading && exerciseViewModel.error == null) {
            exerciseViewModel.loadMore()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Crear Rutina") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Tornar")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    if (nomRutina.isBlank()) {
                        Toast.makeText(context, "Introdueix un nom per a la rutina", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (addedRoutineExercises.isEmpty()) {
                        Toast.makeText(context, "Afegeix almenys un exercici a la rutina", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    isSaving = true
                    val db = FirebaseFirestore.getInstance()
                    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "anonymous"
                    val routineData = hashMapOf(
                        "name" to nomRutina,
                        "userId" to userId,
                        "createdAt" to System.currentTimeMillis(),
                        "exercises" to addedRoutineExercises.map {
                            hashMapOf(
                                "exerciseId" to it.exerciseId,
                                "reps" to it.reps,
                                "weight" to it.weight,
                                "rest" to it.rest
                            )
                        }
                    )

                    // db.collection("routines")

                    // db.collection("users")
                    // .document(firebaseAuth.currentUser!!.uid)
                    // .collection("routines")
                    db.collection("routines")
                        .add(routineData)
                        .addOnSuccessListener {
                            isSaving = false
                            Toast.makeText(context, "Rutina guardada correctament a Firebase!", Toast.LENGTH_SHORT).show()
                            onSaved()
                        }
                        .addOnFailureListener { e ->
                            isSaving = false
                            Toast.makeText(context, "Error en guardar la rutina: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                },
                enabled = !isSaving,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(if (isSaving) "Guardant..." else "Guardar rutina")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Camp per introduir el nom de la rutina
            item {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    OutlinedTextField(
                        value = nomRutina,
                        onValueChange = { nomRutina = it },
                        label = { Text("Nom de la rutina") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Catàleg d'exercicis (Llistat d'exercicis igual que ExerciseScreen amb botó d'afegir)
            item {
                Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)) {
                    Text(
                        text = "Catàleg d'exercicis",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = cercaTmp,
                        onValueChange = { cercaTmp = it },
                        label = { Text("Cerca exercici") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = exercise.gifUrl,
                            contentDescription = exercise.name,
                            contentScale = ContentScale.Crop,
                            error = painterResource(R.drawable.ic_launcher_foreground),
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 12.dp)
                        ) {
                            Text(
                                text = exercise.name.replaceFirstChar { it.uppercase() },
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = exercise.bodyParts.joinToString(", "),
                                color = Color.DarkGray,
                                fontSize = 14.sp
                            )
                        }
                        IconButton(onClick = { selectedExerciseForDialog = exercise }) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Afegir exercici a la rutina"
                            )
                        }
                    }
                }
            }

            // Llistat d'exercicis afegits a la rutina (utilitzant RoutineExercise) al final
            item {
                Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 8.dp)) {
                    Text(
                        text = "Exercicis afegits a la rutina (${addedRoutineExercises.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (addedRoutineExercises.isEmpty()) {
                item {
                    Text(
                        text = "Encara no has afegit cap exercici.",
                        color = Color.Gray,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
            } else {
                items(addedRoutineExercises) { routineEx ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    text = "ID Exercici: ${routineEx.exerciseId}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "Reps: ${routineEx.reps} | Pes: ${routineEx.weight} kg | Descans: ${routineEx.rest}s",
                                    fontSize = 13.sp,
                                    color = Color.DarkGray
                                )
                            }
                            IconButton(onClick = { addedRoutineExercises.remove(routineEx) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar exercici",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Diàleg al clicar al botó d'afegir exercici per mostrar els camps de RoutineExercise
    selectedExerciseForDialog?.let { exercise ->
        var repsText by remember { mutableStateOf("10") }
        var weightText by remember { mutableStateOf("20.0") }
        var restText by remember { mutableStateOf("60") }

        AlertDialog(
            onDismissRequest = { selectedExerciseForDialog = null },
            title = { Text("Configurar ${exercise.name.replaceFirstChar { it.uppercase() }}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = repsText,
                        onValueChange = { repsText = it },
                        label = { Text("Repeticions (reps)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = weightText,
                        onValueChange = { weightText = it },
                        label = { Text("Pes (weight en kg)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = restText,
                        onValueChange = { restText = it },
                        label = { Text("Descans (rest en segons)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val reps = repsText.toIntOrNull() ?: 10
                        val weight = weightText.toDoubleOrNull() ?: 0.0
                        val rest = restText.toIntOrNull() ?: 60

                        addedRoutineExercises.add(
                            RoutineExercise(
                                exerciseId = exercise.exerciseId,
                                reps = reps,
                                weight = weight,
                                rest = rest
                            )
                        )
                        selectedExerciseForDialog = null
                    }
                ) {
                    Text("Afegir")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedExerciseForDialog = null }) {
                    Text("Cancel·lar")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EditRoutineScreenPreview() {
    AppFitnessIvanOrtegaTheme {
        EditRoutineScreen()
    }
}