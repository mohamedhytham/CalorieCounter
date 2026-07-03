package com.example.caloriecounter.database

import com.example.caloriecounter.enums.FoodCategory
import com.example.caloriecounter.enums.WeightUnit
import com.example.caloriecounter.models.FoodItem

object FoodDatabase {
    val foods: List<FoodItem> = listOf(
        // ════════════════ نشويات ════════════════
        FoodItem(
            id = "ST001",
            nameAr = "أرز أبيض مسلوق",
            nameEn = "White Rice Cooked",
            category = FoodCategory.STARCH,
            caloriesPer100g = 130.0,
            carbsPer100g = 28.0,
            proteinPer100g = 2.7,
            fatsPer100g = 0.3,
            fiberPer100g = 0.4,
            sugarPer100g = 0.1,
            sodiumMg = 1.0,
            servingGrams = 150.0,
            servingDescription = "طبق صغير (150غ)",
            defaultUnit = WeightUnit.GRAM,
            availableUnits = listOf(WeightUnit.GRAM, WeightUnit.KG, WeightUnit.CUP, WeightUnit.SERVING)
        ),
        FoodItem(
            id = "ST004",
            nameAr = "خبز بلدي",
            nameEn = "Baladi Bread",
            category = FoodCategory.STARCH,
            caloriesPer100g = 265.0,
            carbsPer100g = 53.0,
            proteinPer100g = 9.0,
            fatsPer100g = 1.3,
            fiberPer100g = 3.0,
            sugarPer100g = 1.0,
            sodiumMg = 475.0,
            servingGrams = 60.0,
            servingDescription = "رغيف متوسط (60غ)",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.SLICE)
        ),
        FoodItem(
            id = "ST005",
            nameAr = "خبز توست",
            nameEn = "Toast Bread",
            category = FoodCategory.STARCH,
            caloriesPer100g = 265.0,
            carbsPer100g = 49.0,
            proteinPer100g = 9.0,
            fatsPer100g = 3.2,
            fiberPer100g = 2.3,
            sugarPer100g = 4.0,
            sodiumMg = 491.0,
            servingGrams = 28.0,
            servingDescription = "شريحة (28غ)",
            defaultUnit = WeightUnit.SLICE,
            availableUnits = listOf(WeightUnit.SLICE, WeightUnit.GRAM, WeightUnit.PIECE)
        ),
        FoodItem(
            id = "ST006",
            nameAr = "بطاطس مسلوقة",
            nameEn = "Boiled Potato",
            category = FoodCategory.STARCH,
            caloriesPer100g = 87.0,
            carbsPer100g = 20.0,
            proteinPer100g = 1.9,
            fatsPer100g = 0.1,
            fiberPer100g = 1.8,
            sugarPer100g = 0.9,
            sodiumMg = 6.0,
            servingGrams = 150.0,
            servingDescription = "حبة متوسطة (150غ)",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.KG)
        ),
        FoodItem(
            id = "ST009",
            nameAr = "شوفان / أوتس",
            nameEn = "Oats",
            category = FoodCategory.STARCH,
            caloriesPer100g = 389.0,
            carbsPer100g = 66.0,
            proteinPer100g = 17.0,
            fatsPer100g = 7.0,
            fiberPer100g = 10.0,
            sugarPer100g = 0.0,
            sodiumMg = 2.0,
            servingGrams = 40.0,
            servingDescription = "نص كوباية (40غ)",
            defaultUnit = WeightUnit.CUP,
            availableUnits = listOf(WeightUnit.CUP, WeightUnit.GRAM, WeightUnit.TABLESPOON)
        ),

        // ════════════════ خضار ════════════════
        FoodItem(
            id = "VG001",
            nameAr = "طماطم",
            nameEn = "Tomato",
            category = FoodCategory.VEGETABLES,
            caloriesPer100g = 18.0,
            carbsPer100g = 3.9,
            proteinPer100g = 0.9,
            fatsPer100g = 0.2,
            fiberPer100g = 1.2,
            sugarPer100g = 2.6,
            sodiumMg = 5.0,
            servingGrams = 120.0,
            servingDescription = "حبة متوسطة",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.KG)
        ),
        FoodItem(
            id = "VG002",
            nameAr = "خيار",
            nameEn = "Cucumber",
            category = FoodCategory.VEGETABLES,
            caloriesPer100g = 16.0,
            carbsPer100g = 3.6,
            proteinPer100g = 0.7,
            fatsPer100g = 0.1,
            fiberPer100g = 0.5,
            sugarPer100g = 1.7,
            sodiumMg = 2.0,
            servingGrams = 100.0,
            servingDescription = "حبة متوسطة",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.SLICE)
        ),
        FoodItem(
            id = "VG003",
            nameAr = "خس",
            nameEn = "Lettuce",
            category = FoodCategory.VEGETABLES,
            caloriesPer100g = 15.0,
            carbsPer100g = 2.9,
            proteinPer100g = 1.4,
            fatsPer100g = 0.2,
            fiberPer100g = 1.3,
            sugarPer100g = 0.8,
            sodiumMg = 28.0,
            servingGrams = 50.0,
            servingDescription = "وعاء سلطة",
            defaultUnit = WeightUnit.SERVING,
            availableUnits = listOf(WeightUnit.SERVING, WeightUnit.GRAM, WeightUnit.CUP)
        ),

        // ════════════════ فاكهة ════════════════
        FoodItem(
            id = "FR001",
            nameAr = "تفاح",
            nameEn = "Apple",
            category = FoodCategory.FRUITS,
            caloriesPer100g = 52.0,
            carbsPer100g = 14.0,
            proteinPer100g = 0.3,
            fatsPer100g = 0.2,
            fiberPer100g = 2.4,
            sugarPer100g = 10.0,
            sodiumMg = 1.0,
            servingGrams = 150.0,
            servingDescription = "حبة متوسطة",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.KG)
        ),
        FoodItem(
            id = "FR002",
            nameAr = "موز",
            nameEn = "Banana",
            category = FoodCategory.FRUITS,
            caloriesPer100g = 89.0,
            carbsPer100g = 23.0,
            proteinPer100g = 1.1,
            fatsPer100g = 0.3,
            fiberPer100g = 2.6,
            sugarPer100g = 12.0,
            sodiumMg = 1.0,
            servingGrams = 120.0,
            servingDescription = "حبة متوسطة",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM)
        ),
        FoodItem(
            id = "FR007",
            nameAr = "فراولة",
            nameEn = "Strawberry",
            category = FoodCategory.FRUITS,
            caloriesPer100g = 32.0,
            carbsPer100g = 7.7,
            proteinPer100g = 0.7,
            fatsPer100g = 0.3,
            fiberPer100g = 2.0,
            sugarPer100g = 5.0,
            sodiumMg = 1.0,
            servingGrams = 150.0,
            servingDescription = "كوب فراولة",
            defaultUnit = WeightUnit.CUP,
            availableUnits = listOf(WeightUnit.CUP, WeightUnit.GRAM, WeightUnit.PIECE)
        ),

        // ════════════════ لحوم ودواجن ════════════════
        FoodItem(
            id = "MT001",
            nameAr = "صدر دجاج مشوي",
            nameEn = "Grilled Chicken Breast",
            category = FoodCategory.MEAT,
            caloriesPer100g = 165.0,
            carbsPer100g = 0.0,
            proteinPer100g = 31.0,
            fatsPer100g = 3.6,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 74.0,
            servingGrams = 100.0,
            servingDescription = "100 غرام",
            defaultUnit = WeightUnit.GRAM,
            availableUnits = listOf(WeightUnit.GRAM, WeightUnit.KG, WeightUnit.PIECE, WeightUnit.SERVING)
        ),
        FoodItem(
            id = "MT004",
            nameAr = "لحمة بقري خالية الدهن",
            nameEn = "Lean Beef",
            category = FoodCategory.MEAT,
            caloriesPer100g = 158.0,
            carbsPer100g = 0.0,
            proteinPer100g = 26.0,
            fatsPer100g = 5.4,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 56.0,
            servingGrams = 100.0,
            servingDescription = "100 غرام",
            defaultUnit = WeightUnit.GRAM,
            availableUnits = listOf(WeightUnit.GRAM, WeightUnit.KG, WeightUnit.SERVING)
        ),

        // ════════════════ أسماك ════════════════
        FoodItem(
            id = "FS002",
            nameAr = "سمك تونة في الماء",
            nameEn = "Tuna in Water",
            category = FoodCategory.FISH,
            caloriesPer100g = 116.0,
            carbsPer100g = 0.0,
            proteinPer100g = 26.0,
            fatsPer100g = 1.0,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 50.0,
            servingGrams = 100.0,
            servingDescription = "علبة صغيرة",
            defaultUnit = WeightUnit.CAN,
            availableUnits = listOf(WeightUnit.CAN, WeightUnit.GRAM, WeightUnit.SERVING)
        ),

        // ════════════════ بيض ════════════════
        FoodItem(
            id = "EG001",
            nameAr = "بيضة مسلوقة كاملة",
            nameEn = "Boiled Egg",
            category = FoodCategory.EGGS,
            caloriesPer100g = 78.0,
            carbsPer100g = 0.6,
            proteinPer100g = 6.0,
            fatsPer100g = 5.3,
            fiberPer100g = 0.0,
            sugarPer100g = 0.6,
            sodiumMg = 62.0,
            servingGrams = 50.0,
            servingDescription = "بيضة واحدة",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.SERVING)
        ),

        // ════════════════ ألبان وجبن ════════════════
        FoodItem(
            id = "DY001",
            nameAr = "لبن زبادي قليل الدسم",
            nameEn = "Low Fat Yogurt",
            category = FoodCategory.DAIRY,
            caloriesPer100g = 63.0,
            carbsPer100g = 7.0,
            proteinPer100g = 5.3,
            fatsPer100g = 1.5,
            fiberPer100g = 0.0,
            sugarPer100g = 7.0,
            sodiumMg = 70.0,
            servingGrams = 245.0,
            servingDescription = "كوب",
            defaultUnit = WeightUnit.CUP,
            availableUnits = listOf(WeightUnit.CUP, WeightUnit.GRAM, WeightUnit.KG)
        ),
        FoodItem(
            id = "DY003",
            nameAr = "جبنة قريش",
            nameEn = "Qureish Cheese",
            category = FoodCategory.DAIRY,
            caloriesPer100g = 98.0,
            carbsPer100g = 3.4,
            proteinPer100g = 11.0,
            fatsPer100g = 4.3,
            fiberPer100g = 0.0,
            sugarPer100g = 2.7,
            sodiumMg = 364.0,
            servingGrams = 100.0,
            servingDescription = "نص كوباية",
            defaultUnit = WeightUnit.CUP,
            availableUnits = listOf(WeightUnit.CUP, WeightUnit.GRAM, WeightUnit.SERVING)
        ),

        // ════════════════ مشروبات (سوائل) ════════════════
        FoodItem(
            id = "BV001",
            nameAr = "ماء",
            nameEn = "Water",
            category = FoodCategory.BEVERAGES,
            caloriesPer100g = 0.0,
            carbsPer100g = 0.0,
            proteinPer100g = 0.0,
            fatsPer100g = 0.0,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 0.0,
            servingGrams = 240.0,
            servingDescription = "كوب",
            defaultUnit = WeightUnit.GLASS,
            availableUnits = listOf(WeightUnit.GLASS, WeightUnit.CUP_LIQUID, WeightUnit.LITER, WeightUnit.MILLILITER, WeightUnit.BOTTLE)
        ),
        FoodItem(
            id = "BV002",
            nameAr = "عصير برتقال طبيعي",
            nameEn = "Fresh Orange Juice",
            category = FoodCategory.BEVERAGES,
            caloriesPer100g = 45.0,
            carbsPer100g = 10.4,
            proteinPer100g = 0.7,
            fatsPer100g = 0.2,
            fiberPer100g = 0.2,
            sugarPer100g = 8.4,
            sodiumMg = 1.0,
            servingGrams = 240.0,
            servingDescription = "كوب",
            defaultUnit = WeightUnit.GLASS,
            availableUnits = listOf(WeightUnit.GLASS, WeightUnit.CUP_LIQUID, WeightUnit.LITER, WeightUnit.MILLILITER, WeightUnit.BOTTLE)
        ),
        FoodItem(
            id = "BV003",
            nameAr = "شاي بدون سكر",
            nameEn = "Unsweetened Tea",
            category = FoodCategory.BEVERAGES,
            caloriesPer100g = 2.0,
            carbsPer100g = 0.4,
            proteinPer100g = 0.0,
            fatsPer100g = 0.0,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 7.0,
            servingGrams = 240.0,
            servingDescription = "كوب",
            defaultUnit = WeightUnit.GLASS,
            availableUnits = listOf(WeightUnit.GLASS, WeightUnit.CUP_LIQUID, WeightUnit.LITER, WeightUnit.MILLILITER)
        ),
        FoodItem(
            id = "BV004",
            nameAr = "قهوة بدون سكر",
            nameEn = "Black Coffee",
            category = FoodCategory.BEVERAGES,
            caloriesPer100g = 2.0,
            carbsPer100g = 0.0,
            proteinPer100g = 0.3,
            fatsPer100g = 0.0,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 5.0,
            servingGrams = 240.0,
            servingDescription = "كوب",
            defaultUnit = WeightUnit.GLASS,
            availableUnits = listOf(WeightUnit.GLASS, WeightUnit.CUP_LIQUID, WeightUnit.LITER, WeightUnit.MILLILITER)
        ),
        FoodItem(
            id = "BV005",
            nameAr = "حليب بالكاكاو قليل دسم",
            nameEn = "Low Fat Chocolate Milk",
            category = FoodCategory.BEVERAGES,
            caloriesPer100g = 83.0,
            carbsPer100g = 11.4,
            proteinPer100g = 4.0,
            fatsPer100g = 2.1,
            fiberPer100g = 0.0,
            sugarPer100g = 10.4,
            sodiumMg = 60.0,
            servingGrams = 240.0,
            servingDescription = "كوب",
            defaultUnit = WeightUnit.GLASS,
            availableUnits = listOf(WeightUnit.GLASS, WeightUnit.CUP_LIQUID, WeightUnit.LITER, WeightUnit.MILLILITER, WeightUnit.BOTTLE)
        ),

        // ════════════════ حلويات ════════════════
        FoodItem(
            id = "SW001",
            nameAr = "عسل أبيض",
            nameEn = "Honey",
            category = FoodCategory.SWEETS,
            caloriesPer100g = 304.0,
            carbsPer100g = 82.0,
            proteinPer100g = 0.3,
            fatsPer100g = 0.0,
            fiberPer100g = 0.2,
            sugarPer100g = 82.0,
            sodiumMg = 4.0,
            servingGrams = 21.0,
            servingDescription = "معلقة كبيرة",
            defaultUnit = WeightUnit.TABLESPOON,
            availableUnits = listOf(WeightUnit.TABLESPOON, WeightUnit.TEASPOON, WeightUnit.GRAM)
        ),
        FoodItem(
            id = "SW002",
            nameAr = "مربى فراولة",
            nameEn = "Strawberry Jam",
            category = FoodCategory.SWEETS,
            caloriesPer100g = 278.0,
            carbsPer100g = 69.0,
            proteinPer100g = 0.4,
            fatsPer100g = 0.1,
            fiberPer100g = 1.0,
            sugarPer100g = 49.0,
            sodiumMg = 32.0,
            servingGrams = 20.0,
            servingDescription = "معلقة كبيرة",
            defaultUnit = WeightUnit.TABLESPOON,
            availableUnits = listOf(WeightUnit.TABLESPOON, WeightUnit.TEASPOON, WeightUnit.GRAM)
        ),
        FoodItem(
            id = "SW003",
            nameAr = "شيكولاتة داكنة 70%",
            nameEn = "Dark Chocolate 70%",
            category = FoodCategory.SWEETS,
            caloriesPer100g = 598.0,
            carbsPer100g = 46.0,
            proteinPer100g = 7.8,
            fatsPer100g = 43.0,
            fiberPer100g = 10.9,
            sugarPer100g = 24.0,
            sodiumMg = 20.0,
            servingGrams = 30.0,
            servingDescription = "3 مربعات",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM)
        ),

        // ════════════════ دهون وزيوت ════════════════
        FoodItem(
            id = "FT001",
            nameAr = "زيت زيتون",
            nameEn = "Olive Oil",
            category = FoodCategory.FATS_OILS,
            caloriesPer100g = 884.0,
            carbsPer100g = 0.0,
            proteinPer100g = 0.0,
            fatsPer100g = 100.0,
            fiberPer100g = 0.0,
            sugarPer100g = 0.0,
            sodiumMg = 2.0,
            servingGrams = 14.0,
            servingDescription = "معلقة كبيرة",
            defaultUnit = WeightUnit.TABLESPOON,
            availableUnits = listOf(WeightUnit.TABLESPOON, WeightUnit.TEASPOON, WeightUnit.MILLILITER, WeightUnit.LITER)
        ),
        FoodItem(
            id = "FT004",
            nameAr = "طحينة",
            nameEn = "Tahini",
            category = FoodCategory.FATS_OILS,
            caloriesPer100g = 592.0,
            carbsPer100g = 17.0,
            proteinPer100g = 17.0,
            fatsPer100g = 53.0,
            fiberPer100g = 10.0,
            sugarPer100g = 0.4,
            sodiumMg = 115.0,
            servingGrams = 15.0,
            servingDescription = "معلقة كبيرة",
            defaultUnit = WeightUnit.TABLESPOON,
            availableUnits = listOf(WeightUnit.TABLESPOON, WeightUnit.TEASPOON, WeightUnit.GRAM)
        ),

        // ════════════════ أكل سريع ════════════════
        FoodItem(
            id = "FF001",
            nameAr = "فلافل (طعمية) - 3 حبات",
            nameEn = "Falafel 3 pieces",
            category = FoodCategory.FAST_FOOD,
            caloriesPer100g = 333.0,
            carbsPer100g = 32.0,
            proteinPer100g = 13.0,
            fatsPer100g = 18.0,
            fiberPer100g = 5.0,
            sugarPer100g = 1.0,
            sodiumMg = 294.0,
            servingGrams = 90.0,
            servingDescription = "3 حبات",
            defaultUnit = WeightUnit.PIECE,
            availableUnits = listOf(WeightUnit.PIECE, WeightUnit.GRAM, WeightUnit.SERVING)
        ),
        FoodItem(
            id = "FF002",
            nameAr = "كشري - طبق متوسط",
            nameEn = "Koshari Medium",
            category = FoodCategory.FAST_FOOD,
            caloriesPer100g = 180.0,
            carbsPer100g = 37.0,
            proteinPer100g = 5.5,
            fatsPer100g = 1.5,
            fiberPer100g = 2.0,
            sugarPer100g = 2.0,
            sodiumMg = 400.0,
            servingGrams = 300.0,
            servingDescription = "طبق متوسط",
            defaultUnit = WeightUnit.SERVING,
            availableUnits = listOf(WeightUnit.SERVING, WeightUnit.GRAM, WeightUnit.KG)
        ),
        FoodItem(
            id = "FF003",
            nameAr = "شاورما دجاج",
            nameEn = "Chicken Shawarma",
            category = FoodCategory.FAST_FOOD,
            caloriesPer100g = 185.0,
            carbsPer100g = 18.0,
            proteinPer100g = 14.0,
            fatsPer100g = 7.0,
            fiberPer100g = 0.6,
            sugarPer100g = 2.0,
            sodiumMg = 600.0,
            servingGrams = 150.0,
            servingDescription = "وجبة متوسطة",
            defaultUnit = WeightUnit.SERVING,
            availableUnits = listOf(WeightUnit.SERVING, WeightUnit.GRAM, WeightUnit.PIECE)
        )
    )

    // ── Index maps for fast lookup ──
    private val byId = foods.associateBy { it.id }
    private val byCategory = foods.groupBy { it.category }

    fun findById(id: String): FoodItem? = byId[id]

    fun findByCategory(category: FoodCategory): List<FoodItem> = byCategory[category] ?: emptyList()

    fun search(query: String): List<FoodItem> =
        foods.filter {
            it.nameAr.contains(query, ignoreCase = true) ||
                    it.nameEn.contains(query, ignoreCase = true) ||
                    it.id.equals(query, ignoreCase = true)
        }

    fun totalItems(): Int = foods.size

    fun allCategories(): List<FoodCategory> = FoodCategory.values().toList()

    fun getAllFoods(): List<FoodItem> = foods
}