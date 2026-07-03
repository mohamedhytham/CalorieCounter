package com.example.caloriecounter.Calorie

import com.example.caloriecounter.enums.MealTime
import com.example.caloriecounter.model.MealLog
import com.example.caloriecounter.model.NutritionInfo



data class DailyLog(
    val date: String,
    val goalCalories: Double = 2000.0,
    val goalCarbs: Double = 250.0,
    val goalProtein: Double = 100.0,
    val goalFat: Double = 66.0,
    val meals: MutableList<MealLog> = mutableListOf()
) {
    fun getMealOrCreate(mealTime: MealTime): MealLog {
        val existing = meals.find { it.mealTime == mealTime }
        return existing ?: MealLog(mealTime).also { meals.add(it) }
    }

    val totalNutrition: NutritionInfo
        get() {
            var total = NutritionInfo()
            meals.forEach { total += it.totalNutrition }
            return total
        }

    val remainingCalories: Double
        get() = goalCalories - totalNutrition.calories

    val calorieProgress: Double
        get() = if (goalCalories > 0) (totalNutrition.calories / goalCalories) * 100 else 0.0

    val carbProgress: Double
        get() = if (goalCarbs > 0) (totalNutrition.carbs / goalCarbs) * 100 else 0.0

    val proteinProgress: Double
        get() = if (goalProtein > 0) (totalNutrition.protein / goalProtein) * 100 else 0.0

    val fatProgress: Double
        get() = if (goalFat > 0) (totalNutrition.fats / goalFat) * 100 else 0.0

    val carbPercent: Double
        get() = if (totalNutrition.calories > 0) (totalNutrition.carbs * 4 / totalNutrition.calories) * 100 else 0.0

    val proteinPercent: Double
        get() = if (totalNutrition.calories > 0) (totalNutrition.protein * 4 / totalNutrition.calories) * 100 else 0.0

    val fatPercent: Double
        get() = if (totalNutrition.calories > 0) (totalNutrition.fats * 9 / totalNutrition.calories) * 100 else 0.0
}