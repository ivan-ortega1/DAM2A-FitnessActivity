package org.insbaixcamp.appfitnessivanortega.model

data class RoutineExercise(
    val exerciseId: String,
    val reps: Int,
    val weight: Double,
    val rest: Int
) {
}