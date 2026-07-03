package com.example.caloriecounter.model

import com.example.caloriecounter.enums.MealTime

data class MealLog(
    val mealTime: MealTime,
    val foods: MutableList<LoggedFood> = mutableListOf(),
    val timeString: String = ""
) {
    val totalNutrition: NutritionInfo
        get() = foods.fold(NutritionInfo(0.0, 0.0, 0.0, 0.0)) { acc, f -> acc + f.nutrition }

    fun addFood(food: LoggedFood) = foods.add(food)
    fun removeFood(index: Int) = if (index in foods.indices) foods.removeAt(index) else null
}