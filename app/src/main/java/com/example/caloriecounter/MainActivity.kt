package com.example.caloriecounter

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.caloriecounter.Calorie.CalorieCounter
import com.example.caloriecounter.Calorie.DailyLog
import com.example.caloriecounter.database.FoodDatabase
import com.example.caloriecounter.enums.MealTime
import com.example.caloriecounter.enums.WeightUnit
import com.example.caloriecounter.ui.theme.CalorieCounterTheme
import com.example.caloriecounter.utils.LanguagePrefs
import com.example.caloriecounter.utils.LocalizationManager
import kotlin.math.roundToInt
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ طبق اللغة المحفوظة
        val savedLanguage = LanguagePrefs.getLanguage(this)
        LocalizationManager.setLocale(this, savedLanguage)

        setContent {
            CalorieCounterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F5F5)
                ) {
                    CalorieScreen()
                }
            }
        }
    }

    /**
     * تغيير اللغة وإعادة تشغيل النشاط
     */
    fun changeLanguage(languageCode: String) {
        // حفظ اللغة
        LanguagePrefs.saveLanguage(this, languageCode)

        // تغيير اللغة
        LocalizationManager.setLocale(this, languageCode)

        // إعادة تشغيل النشاط
        recreate()
    }

    override fun attachBaseContext(newBase: android.content.Context) {
        // ✅ تطبيق اللغة قبل إنشاء الـ Context
        val savedLanguage = LanguagePrefs.getLanguage(newBase)
        val context = LocalizationManager.setLocale(newBase, savedLanguage)
        super.attachBaseContext(context)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalorieScreen() {
    val context = LocalContext.current
    val activity = context as? MainActivity
    val today = getCurrentDate()
    var showMealsDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }

    val counter = remember {
        CalorieCounter(
            goalCalories = 2100.0,
            goalCarbs = 262.0,
            goalProtein = 105.0,
            goalFat = 70.0
        )
    }

    // إضافة الأكل
    counter.clearDay(today)

    val bread = FoodDatabase.findById("ST004")
    if (bread != null) {
        counter.addFood(today, MealTime.BREAKFAST, bread.id, 60.0, WeightUnit.GRAM, note = "عيش بلدي")
    }

    val cheese = FoodDatabase.findById("DY003")
    if (cheese != null) {
        counter.addFood(today, MealTime.BREAKFAST, cheese.id, 100.0, WeightUnit.GRAM, note = "جبنة قريش")
    }

    val rice = FoodDatabase.findById("ST001")
    if (rice != null) {
        counter.addFood(today, MealTime.LUNCH, rice.id, 150.0, WeightUnit.GRAM, note = "أرز")
    }

    val chicken = FoodDatabase.findById("MT001")
    if (chicken != null) {
        counter.addFood(today, MealTime.LUNCH, chicken.id, 150.0, WeightUnit.GRAM, note = "صدر دجاج")
    }

    val summary = counter.getDailySummary(today)
    val total = summary?.totalNutrition

    val calories = total?.calories?.roundToInt() ?: 0
    val carbs = total?.carbs?.roundToInt() ?: 0
    val protein = total?.protein?.roundToInt() ?: 0
    val fats = total?.fats?.roundToInt() ?: 0

    val calorieProgress = if (2100 > 0) (calories.toFloat() / 2100 * 100).toInt() else 0
    val carbProgress = if (262 > 0) (carbs.toFloat() / 262 * 100).toInt() else 0
    val proteinProgress = if (105 > 0) (protein.toFloat() / 105 * 100).toInt() else 0
    val fatProgress = if (70 > 0) (fats.toFloat() / 70 * 100).toInt() else 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color(0xFF2E7D32)
                ),
                actions = {
                    IconButton(onClick = { showLanguageDialog = true }) {
                        Icon(
                            Icons.Default.Language,
                            contentDescription = stringResource(R.string.language),
                            tint = Color(0xFF2E7D32)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showMealsDialog = true },
                containerColor = Color(0xFF2E7D32)
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_meal), tint = Color.White)
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                DateCard(date = today)
            }

            item {
                CaloriesCard(
                    calories = calories,
                    progress = calorieProgress
                )
            }

            item {
                MacroCards(
                    carbs = carbs,
                    protein = protein,
                    fats = fats,
                    carbProgress = carbProgress,
                    proteinProgress = proteinProgress,
                    fatProgress = fatProgress
                )
            }

            item {
                MealsDetailButton(
                    onClick = { showMealsDialog = true }
                )
            }
        }
    }

    if (showMealsDialog) {
        MealsBottomSheet(
            summary = summary,
            counter = counter,
            today = today,
            onDismiss = { showMealsDialog = false }
        )
    }

    if (showLanguageDialog) {
        LanguageDialog(
            onDismiss = { showLanguageDialog = false },
            onLanguageChange = { languageCode ->
                activity?.changeLanguage(languageCode)
            }
        )
    }
}

@Composable
fun DateCard(date: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2E7D32))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = stringResource(R.string.today),
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp
                )
                Text(
                    text = date,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Icon(
                imageVector = Icons.Default.CalendarToday,
                contentDescription = "Calendar",
                tint = Color.White
            )
        }
    }
}

@Composable
fun CaloriesCard(calories: Int, progress: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.daily_calories),
                fontSize = 16.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = { progress / 100f },
                    modifier = Modifier.fillMaxSize(),
                    strokeWidth = 12.dp,
                    color = Color(0xFF4CAF50),
                    trackColor = Color(0xFFE8F5E9)
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$calories",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )
                    Text(
                        text = "/ 2100 ${stringResource(R.string.kcal)}",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "$progress%",
                        fontSize = 14.sp,
                        color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = Color(0xFF4CAF50),
                trackColor = Color(0xFFE8F5E9)
            )
        }
    }
}

@Composable
fun MacroCards(
    carbs: Int, protein: Int, fats: Int,
    carbProgress: Int, proteinProgress: Int, fatProgress: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MacroCard(
            modifier = Modifier.weight(1f),
            icon = Icons.Default.Grain,
            title = stringResource(R.string.carbs),
            value = carbs,
            goal = 262,
            progress = carbProgress,
            color = Color(0xFFFF9800)
        )
        MacroCard(
            modifier = Modifier.weight(1f),
            icon = Icons.Default.FitnessCenter,
            title = stringResource(R.string.protein),
            value = protein,
            goal = 105,
            progress = proteinProgress,
            color = Color(0xFF2196F3)
        )
        MacroCard(
            modifier = Modifier.weight(1f),
            icon = Icons.Default.LocalFireDepartment,
            title = stringResource(R.string.fat),
            value = fats,
            goal = 70,
            progress = fatProgress,
            color = Color(0xFFF44336)
        )
    }
}

@Composable
fun MacroCard(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: Int,
    goal: Int,
    progress: Int,
    color: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "$value / $goal",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp),
                color = color,
                trackColor = color.copy(alpha = 0.2f)
            )
            Text(
                text = "$progress%",
                fontSize = 12.sp,
                color = color
            )
        }
    }
}

@Composable
fun MealsDetailButton(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2E7D32))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Restaurant,
                    contentDescription = stringResource(R.string.meal_details),
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.meal_details),
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "View",
                tint = Color.White
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealsBottomSheet(
    summary: DailyLog?,
    counter: CalorieCounter,
    today: String,
    onDismiss: () -> Unit
) {
    var showAddMealDialog by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.heightIn(max = 800.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📋 ${stringResource(R.string.meal_details)}",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )
                IconButton(onClick = { showAddMealDialog = true }) {
                    Icon(
                        imageVector = Icons.Default.AddCircle,
                        contentDescription = stringResource(R.string.add_meal),
                        tint = Color(0xFF2E7D32),
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (summary == null || summary.meals.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.no_meals),
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }
            } else {
                summary.meals.sortedBy { it.mealTime.ordinal }.forEach { meal ->
                    if (meal.foods.isEmpty()) return@forEach

                    val mealTotal = meal.totalNutrition
                    val mealName = when (meal.mealTime) {
                        MealTime.BREAKFAST -> "🌅 ${stringResource(R.string.breakfast)}"
                        MealTime.MORNING_SNACK -> "☕ ${stringResource(R.string.morning_snack)}"
                        MealTime.LUNCH -> "🍽️ ${stringResource(R.string.lunch)}"
                        MealTime.AFTERNOON_SNACK -> "🍎 ${stringResource(R.string.afternoon_snack)}"
                        MealTime.DINNER -> "🌙 ${stringResource(R.string.dinner)}"
                        MealTime.LATE_SNACK -> "🌜 ${stringResource(R.string.late_snack)}"
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "$mealName (${mealTotal.calories.roundToInt()} ${stringResource(R.string.kcal)})",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            meal.foods.forEachIndexed { index, food ->
                                val nutrition = food.nutrition
                                val unitSymbol = if (food.unit.isLiquid) "مل" else stringResource(R.string.gram)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row {
                                        Text(
                                            text = "${index + 1}.",
                                            color = Color.Gray,
                                            modifier = Modifier.width(20.dp)
                                        )
                                        Text(
                                            text = food.food.nameEn,
                                            modifier = Modifier.width(80.dp)
                                        )
                                        Text(
                                            text = "${food.amountGrams.roundToInt()}$unitSymbol",
                                            color = Color.Gray
                                        )
                                    }
                                    Row {
                                        Text(
                                            text = "${nutrition.calories.roundToInt()} ${stringResource(R.string.kcal)}",
                                            color = Color(0xFF2E7D32),
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.width(60.dp)
                                        )
                                        Text(
                                            text = "C:${nutrition.carbs.roundToInt()}",
                                            color = Color(0xFFFF9800),
                                            modifier = Modifier.width(50.dp)
                                        )
                                        Text(
                                            text = "P:${nutrition.protein.roundToInt()}",
                                            color = Color(0xFF2196F3),
                                            modifier = Modifier.width(50.dp)
                                        )
                                        Text(
                                            text = "F:${nutrition.fats.roundToInt()}",
                                            color = Color(0xFFF44336),
                                            modifier = Modifier.width(50.dp)
                                        )
                                    }
                                }
                            }

                            Divider(modifier = Modifier.padding(vertical = 8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(R.string.total),
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF2E7D32)
                                )
                                Row {
                                    Text(
                                        text = "${mealTotal.calories.roundToInt()} ${stringResource(R.string.kcal)}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF2E7D32),
                                        modifier = Modifier.width(60.dp)
                                    )
                                    Text(
                                        text = "C:${mealTotal.carbs.roundToInt()}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFFF9800),
                                        modifier = Modifier.width(50.dp)
                                    )
                                    Text(
                                        text = "P:${mealTotal.protein.roundToInt()}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF2196F3),
                                        modifier = Modifier.width(50.dp)
                                    )
                                    Text(
                                        text = "F:${mealTotal.fats.roundToInt()}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFF44336),
                                        modifier = Modifier.width(50.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                val total = summary.totalNutrition
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2E7D32))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "📊 ${stringResource(R.string.total)}",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "🔥 ${total.calories.roundToInt()} ${stringResource(R.string.kcal)}",
                                color = Color.White
                            )
                            Text(
                                text = "🌾 C:${total.carbs.roundToInt()}${stringResource(R.string.gram)}",
                                color = Color(0xFFFF9800)
                            )
                            Text(
                                text = "🍗 P:${total.protein.roundToInt()}${stringResource(R.string.gram)}",
                                color = Color(0xFF2196F3)
                            )
                            Text(
                                text = "🫒 F:${total.fats.roundToInt()}${stringResource(R.string.gram)}",
                                color = Color(0xFFF44336)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showAddMealDialog) {
        AddMealDialog(
            counter = counter,
            today = today,
            onDismiss = {
                showAddMealDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMealDialog(
    counter: CalorieCounter,
    today: String,
    onDismiss: () -> Unit
) {
    var selectedMealTime by remember { mutableStateOf(MealTime.BREAKFAST) }
    var selectedFoodId by remember { mutableStateOf("") }
    var selectedUnit by remember { mutableStateOf(WeightUnit.GRAM) }
    var amountText by remember { mutableStateOf("") }
    var noteText by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }

    val foodList = remember { FoodDatabase.getAllFoods() }
    var filteredFoods by remember { mutableStateOf(foodList) }

    LaunchedEffect(searchQuery) {
        if (searchQuery.isNotEmpty()) {
            filteredFoods = foodList.filter {
                it.nameAr.contains(searchQuery, ignoreCase = true) ||
                        it.nameEn.contains(searchQuery, ignoreCase = true)
            }
        } else {
            filteredFoods = foodList
        }
    }

    LaunchedEffect(selectedFoodId) {
        val food = FoodDatabase.findById(selectedFoodId)
        selectedUnit = food?.defaultUnit ?: WeightUnit.GRAM
    }

    val suggestedFoods = if (filteredFoods.size > 10) filteredFoods.take(10) else filteredFoods

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "➕ ${stringResource(R.string.add_meal)}",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 500.dp)
            ) {
                Text(
                    text = "${stringResource(R.string.meal_type)}:",
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MealTime.values().forEach { mealTime ->
                        val label = when (mealTime) {
                            MealTime.BREAKFAST -> "🌅 ${stringResource(R.string.breakfast)}"
                            MealTime.MORNING_SNACK -> "☕ ${stringResource(R.string.morning_snack)}"
                            MealTime.LUNCH -> "🍽️ ${stringResource(R.string.lunch)}"
                            MealTime.AFTERNOON_SNACK -> "🍎 ${stringResource(R.string.afternoon_snack)}"
                            MealTime.DINNER -> "🌙 ${stringResource(R.string.dinner)}"
                            MealTime.LATE_SNACK -> "🌜 ${stringResource(R.string.late_snack)}"
                        }
                        FilterChip(
                            selected = selectedMealTime == mealTime,
                            onClick = { selectedMealTime = mealTime },
                            label = { Text(label, fontSize = 10.sp) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.search_food),
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(stringResource(R.string.search_food)) },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "مسح")
                            }
                        }
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (suggestedFoods.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 150.dp)
                    ) {
                        suggestedFoods.forEach { food ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp)
                                    .clickable {
                                        selectedFoodId = food.id
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (selectedFoodId == food.id)
                                        Color(0xFFE8F5E9) else Color.White
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "${food.nameAr} (${food.nameEn})",
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = "${food.caloriesPer100g} kcal/100g",
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                } else if (searchQuery.isNotEmpty()) {
                    Text(
                        text = "لا توجد نتائج للبحث",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${stringResource(R.string.amount)}:",
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.width(50.dp)
                    )

                    OutlinedTextField(
                        value = amountText,
                        onValueChange = { amountText = it },
                        modifier = Modifier.weight(0.4f),
                        singleLine = true,
                        placeholder = { Text("مثال: 2") }
                    )

                    var expanded by remember { mutableStateOf(false) }
                    Box(modifier = Modifier.weight(0.5f)) {
                        OutlinedButton(
                            onClick = { expanded = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(selectedUnit.arabicName)
                            Spacer(modifier = Modifier.weight(1f))
                            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                        }
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            val food = FoodDatabase.findById(selectedFoodId)
                            val units = food?.availableUnits ?: listOf(WeightUnit.GRAM)
                            units.forEach { unit ->
                                DropdownMenuItem(
                                    text = { Text("${unit.arabicName} (${unit.symbol})") },
                                    onClick = {
                                        selectedUnit = unit
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    placeholder = { Text(stringResource(R.string.note)) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val amount = amountText.toDoubleOrNull() ?: 0.0
                    if (selectedFoodId.isNotEmpty() && amount > 0) {
                        val food = FoodDatabase.findById(selectedFoodId)
                        food?.let {
                            counter.addFood(today, selectedMealTime, it.id, amount, selectedUnit, note = noteText)
                            onDismiss()
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                enabled = selectedFoodId.isNotEmpty() && amountText.toDoubleOrNull() ?: 0.0 > 0
            ) {
                Text(stringResource(R.string.add))
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}

@Composable
fun LanguageDialog(
    onDismiss: () -> Unit,
    onLanguageChange: (String) -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = LocalizationManager.getCurrentLanguage(context)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.select_language),
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 300.dp)
            ) {
                val languages = listOf(
                    "ar" to "🇸🇦 ${stringResource(R.string.arabic)}",
                    "en" to "🇬🇧 ${stringResource(R.string.english)}",
                    "fr" to "🇫🇷 ${stringResource(R.string.french)}",
                    "es" to "🇪🇸 ${stringResource(R.string.spanish)}",
                    "de" to "🇩🇪 ${stringResource(R.string.german)}"
                )

                languages.forEach { (code, displayName) ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                if (code != currentLanguage) {
                                    onLanguageChange(code)
                                }
                                onDismiss()
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (code == currentLanguage)
                                Color(0xFFE8F5E9) else Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = displayName,
                                fontSize = 16.sp,
                                fontWeight = if (code == currentLanguage) FontWeight.Bold else FontWeight.Normal,
                                color = if (code == currentLanguage) Color(0xFF2E7D32) else Color.Black
                            )
                            if (code == currentLanguage) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = Color(0xFF2E7D32)
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}

fun getCurrentDate(): String {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return dateFormat.format(Date())
}