package com.example.caloriecounter.model

data class NutritionInfo(
    val calories: Double = 0.0,
    val carbs: Double = 0.0,
    val protein: Double = 0.0,
    val fats: Double = 0.0
) {
    operator fun plus(other: NutritionInfo): NutritionInfo {
        return NutritionInfo(
            calories = this.calories + other.calories,
            carbs = this.carbs + other.carbs,
            protein = this.protein + other.protein,
            fats = this.fats + other.fats
        )
    }
}