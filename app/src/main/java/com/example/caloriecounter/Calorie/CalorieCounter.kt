package com.example.caloriecounter.Calorie

import com.example.caloriecounter.database.FoodDatabase
import com.example.caloriecounter.enums.MealTime
import com.example.caloriecounter.enums.WeightUnit
import com.example.caloriecounter.model.LoggedFood
import com.example.caloriecounter.model.NutritionInfo

import com.example.caloriecounter.models.FoodItem
import kotlin.math.roundToInt

class CalorieCounter(
    goalCalories: Double = 2000.0,
    goalCarbs: Double = 250.0,
    goalProtein: Double = 100.0,
    goalFat: Double = 66.0
) {
    private val dailyLogs = mutableMapOf<String, DailyLog>()
    private var defaultGoal = NutritionInfo(goalCalories, goalCarbs, goalProtein, goalFat)

    fun getOrCreateDay(date: String): DailyLog =
        dailyLogs.getOrPut(date) {
            DailyLog(
                date,
                goalCalories = defaultGoal.calories,
                goalCarbs = defaultGoal.carbs,
                goalProtein = defaultGoal.protein,
                goalFat = defaultGoal.fats
            )
        }

    fun setGoals(calories: Double, carbs: Double, protein: Double, fat: Double) {
        defaultGoal = NutritionInfo(calories, carbs, protein, fat)
    }

    fun addFood(
        date: String,
        mealTime: MealTime,
        foodId: String,
        amountGrams: Double,
        unit: WeightUnit = WeightUnit.GRAM,
        note: String = ""
    ): Boolean {
        val food = FoodDatabase.findById(foodId) ?: return false
        val log = getOrCreateDay(date).getMealOrCreate(mealTime)
        log.addFood(LoggedFood(food, amountGrams, unit, amountGrams / unit.toGrams, note))
        return true
    }

    fun addFood(
        date: String,
        mealTime: MealTime,
        food: FoodItem,
        amountGrams: Double,
        note: String = ""
    ) {
        val log = getOrCreateDay(date).getMealOrCreate(mealTime)
        log.addFood(LoggedFood(food, amountGrams, note = note))
    }

    fun getDailySummary(date: String): DailyLog? = dailyLogs[date]

    fun clearDay(date: String) {
        dailyLogs.remove(date)
    }

    fun clearAllData() {
        dailyLogs.clear()
    }

    fun getAllDates(): List<String> = dailyLogs.keys.sorted()

    fun printDailySummary(date: String) {
        val day = dailyLogs[date] ?: run {
            println("❌ No record for the day $date")
            return
        }
        val t = day.totalNutrition
        val sep = "=".repeat(65)
        val sub = "-".repeat(65)

        println("\n$sep")
        println("     📅 سجل يوم  $date")
        println(sep)

        day.meals.sortedBy { it.mealTime.ordinal }.forEach { meal ->
            if (meal.foods.isEmpty()) return@forEach
            val mt = meal.totalNutrition
            println("\n  ${meal.mealTime.emoji}  ${meal.mealTime.arabicName}   " +
                    "(${mt.calories.roundToInt()} سعرة)")
            println("  $sub")
            meal.foods.forEachIndexed { i, lf ->
                val n = lf.nutrition
                // ✅ استخدم nameEn بدل nameAr
                println("  ${i + 1}. ${lf.food.nameEn.padEnd(28)} ${lf.amountGrams.roundToInt()}g →" +
                        "  ${n.calories.roundToInt()} kcal" +
                        "  |  C:${n.carbs.roundToInt()}  P:${n.protein.roundToInt()}  F:${n.fats.roundToInt()}")
            }
            println("     ${" ".repeat(28)} ─────  ${mt.calories.roundToInt()} kcal" +
                    "  |  C:${mt.carbs.roundToInt()}  P:${mt.protein.roundToInt()}  F:${mt.fats.roundToInt()}")
        }

        println("\n$sub")
        println("  📊  الإجمالي اليومي:")
        println()

        fun progressBar(pct: Double, width: Int = 30): String {
            val filled = ((pct / 100.0) * width).roundToInt().coerceIn(0, width)
            val bar = "█".repeat(filled) + "░".repeat(width - filled)
            val label = if (pct > 100) "⚠️ زيادة!" else "${pct.roundToInt()}%"
            return "[$bar] $label"
        }

        println("  🔥 السعرات  : ${t.calories.roundToInt()} / ${day.goalCalories.roundToInt()} kcal" +
                "   (المتبقي: ${day.remainingCalories.roundToInt()})")
        println("     ${progressBar(day.calorieProgress)}")

        println()
        println("  🌾 الكارب   : ${t.carbs.roundToInt()}غ / ${day.goalCarbs.roundToInt()}غ" +
                "   (${day.carbPercent.roundToInt()}% من السعرات)")
        println("     ${progressBar(day.carbProgress)}")

        println()
        println("  🍗 البروتين  : ${t.protein.roundToInt()}غ / ${day.goalProtein.roundToInt()}غ" +
                "   (${day.proteinPercent.roundToInt()}% من السعرات)")
        println("     ${progressBar(day.proteinProgress)}")

        println()
        println("  🫒 الدهون  : ${t.fats.roundToInt()}غ / ${day.goalFat.roundToInt()}غ" +
                "   (${day.fatPercent.roundToInt()}% من السعرات)")
        println("     ${progressBar(day.fatProgress)}")

        println()
        println("$sub")
        println("  💡 الحالة:")
        when {
            t.calories < day.goalCalories * 0.8 ->
                println("  ⚠️  السعرات أقل من الهدف - حاول تكمل وجباتك")
            t.calories > day.goalCalories * 1.1 ->
                println("  ❌ تجاوزت الهدف اليومي!")
            else ->
                println("  ✅ ممتاز! أنت في النطاق المستهدف.")
        }
        if (t.protein < day.goalProtein * 0.8)
            println("  ⚠️ البروتين منخفض - حاول تزيد مصادره")
        if (t.fats > day.goalFat * 1.2)
            println("  ⚠️ الدهون مرتفعة - راجع مصادر الدهون")

        println(sep)
    }
}