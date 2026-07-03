package com.example.caloriecounter.model

import com.example.caloriecounter.enums.MealTime

data class DailyLog(
    val date: String,
    val meals: MutableList<MealLog> = mutableListOf(),
    val goalCalories: Double = 2000.0,
    val goalCarbs: Double = 250.0,
    val goalProtein: Double = 100.0,
    val goalFat: Double = 66.0
) {
    val totalNutrition: NutritionInfo
        get() = meals.fold(NutritionInfo(0.0, 0.0, 0.0, 0.0)) { acc, m -> acc + m.totalNutrition }

    val remainingCalories get() = goalCalories - totalNutrition.calories
    val remainingCarbs get() = goalCarbs - totalNutrition.carbs
    val remainingProtein get() = goalProtein - totalNutrition.protein
    val remainingFat get() = goalFat - totalNutrition.fats

    val calorieProgress get() = if (goalCalories > 0) (totalNutrition.calories / goalCalories * 100) else 0.0
    val carbProgress get() = if (goalCarbs > 0) (totalNutrition.carbs / goalCarbs * 100) else 0.0
    val proteinProgress get() = if (goalProtein > 0) (totalNutrition.protein / goalProtein * 100) else 0.0
    val fatProgress get() = if (goalFat > 0) (totalNutrition.fats / goalFat * 100) else 0.0

    fun getMealOrCreate(mealTime: MealTime): MealLog {
        return meals.find { it.mealTime == mealTime }
            ?: MealLog(mealTime).also { meals.add(it) }
    }
}