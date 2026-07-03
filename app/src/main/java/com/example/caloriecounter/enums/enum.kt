package com.example.caloriecounter.enums

enum class FoodCategory(val arabicName: String, val emoji: String) {
    STARCH("نشويات", "🌾"),
    VEGETABLES("خضار", "🥗"),
    FRUITS("فاكهة", "🍎"),
    MEAT("لحوم ودواجن", "🍗"),
    FISH("أسماك", "🐟"),
    EGGS("بيض", "🥚"),
    DAIRY("ألبان وجبن", "🧀"),
    LEGUMES("بقوليات", "🫘"),
    NUTS("مكسرات", "🌰"),
    FATS_OILS("دهون وزيوت", "🫒"),
    SWEETS("حلويات", "🍰"),
    BEVERAGES("مشروبات", "☕"),
    SAUCES("صلصات وتوابل", "🧂"),
    FAST_FOOD("أكل سريع", "🍔")
}

enum class MealTime(val arabicName: String, val emoji: String) {
    BREAKFAST("فطار", "🌅"),
    MORNING_SNACK("سناك صباحي", "☕"),
    LUNCH("غداء", "🍽️"),
    AFTERNOON_SNACK("سناك مسائي", "🍎"),
    DINNER("عشاء", "🌙"),
    LATE_SNACK("سناك ليلي", "🌜"),
}

enum class WeightUnit(
    val arabicName: String,
    val toGrams: Double,
    val symbol: String,
    val isLiquid: Boolean = false  // للتمييز بين السوائل والمواد الصلبة
) {
    // ✅ وحدات الوزن (للأكل الصلب)
    GRAM("غرام", 1.0, "غ", false),
    KG("كيلوغرام", 1000.0, "كغ", false),
    PIECE("حبة", 100.0, "حبة", false),
    SLICE("شريحة", 30.0, "شريحة", false),
    CUP("كوب", 128.0, "كوب", false),
    TABLESPOON("ملعقة كبيرة", 15.0, "ملعقة", false),
    TEASPOON("ملعقة صغيرة", 5.0, "ملعقة", false),
    SERVING("حصة", 100.0, "حصة", false),

    // ✅ وحدات السوائل (للشرب)
    MILLILITER("ملليلتر", 1.0, "مل", true),
    LITER("لتر", 1000.0, "ل", true),
    CUP_LIQUID("كوب سائل", 240.0, "كوب", true),
    GLASS("كأس", 250.0, "كأس", true),
    BOTTLE("زجاجة", 500.0, "زجاجة", true),
    CAN("علبة", 330.0, "علبة", true)
}