package com.example.caloriecounter.models

import com.example.caloriecounter.enums.FoodCategory
import com.example.caloriecounter.enums.WeightUnit
import com.example.caloriecounter.model.NutritionInfo

data class FoodItem(
    val id: String,
    val nameAr: String,
    val nameEn: String,
    val category: FoodCategory,
    val caloriesPer100g: Double,
    val carbsPer100g: Double,
    val proteinPer100g: Double,
    val fatsPer100g: Double,
    val fiberPer100g: Double = 0.0,
    val sugarPer100g: Double = 0.0,
    val sodiumMg: Double = 0.0,
    val servingGrams: Double = 100.0,
    val servingDescription: String = "100 غرام",
    // ✅ الوحدة الافتراضية
    val defaultUnit: WeightUnit = WeightUnit.GRAM,
    // ✅ الوحدات المتاحة لهذا الطعام
    val availableUnits: List<WeightUnit> = listOf(WeightUnit.GRAM, WeightUnit.KG, WeightUnit.PIECE)
) {
    fun getNutritionForGrams(grams: Double): NutritionInfo {
        val ratio = grams / 100.0
        return NutritionInfo(
            calories = caloriesPer100g * ratio,
            carbs = carbsPer100g * ratio,
            protein = proteinPer100g * ratio,
            fats = fatsPer100g * ratio
        )
    }
}