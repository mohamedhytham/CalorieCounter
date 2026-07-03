package com.example.caloriecounter.model

import com.example.caloriecounter.enums.WeightUnit
import com.example.caloriecounter.models.FoodItem

data class LoggedFood(
    val food: FoodItem,
    val amountGrams: Double,
    val unit: WeightUnit = WeightUnit.GRAM,
    val quantity: Double = 1.0,
    val note: String = ""
) {
    val nutrition: NutritionInfo
        get() {
            val actualGrams = when (unit) {
                WeightUnit.GRAM -> amountGrams
                else -> amountGrams * unit.toGrams / 100.0
            }
            val ratio = actualGrams / 100.0
            return NutritionInfo(
                calories = food.caloriesPer100g * ratio,
                carbs = food.carbsPer100g * ratio,
                protein = food.proteinPer100g * ratio,
                fats = food.fatsPer100g * ratio
            )
        }
}