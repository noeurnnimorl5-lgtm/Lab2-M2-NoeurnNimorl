package com.example.recipefinder.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.recipefinder.ui.onboarding.PrimaryOrange
import com.example.recipefinder.ui.onboarding.SoftPeach
import com.example.recipefinder.ui.viewmodel.MealViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailScreen(
    navController: NavController,
    mealId: String,
    viewModel: MealViewModel = hiltViewModel()
) {
    LaunchedEffect(mealId) {
        viewModel.loadMealById(mealId)
    }

    val meal by viewModel.selectedMeal.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val favourites by viewModel.favourites.collectAsState()
    val isFav = remember(favourites, meal) {
        meal?.let { m -> favourites.any { it.id == m.id } } ?: false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(meal?.name ?: "Recipe Detail", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    meal?.let { m ->
                        IconButton(onClick = { viewModel.toggleFavourite(m) }) {
                            Icon(
                                imageVector = if (isFav) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = null,
                                tint = PrimaryOrange
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = PrimaryOrange)
            }
            return@Scaffold
        }

        meal?.let { m ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                // --- Hero Image ---
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .background(SoftPeach),
                    contentAlignment = Alignment.Center
                ) {
                    if (m.imageUrl.isNotEmpty()) {
                        AsyncImage(
                            model = m.imageUrl,
                            contentDescription = m.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text("🍽️", fontSize = 90.sp)
                    }
                }

                Column(modifier = Modifier.padding(16.dp)) {

                    // --- Title ---
                    Text(
                        text = m.name,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 32.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // --- Tags ---
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (m.category.isNotEmpty()) {
                            Surface(color = SoftPeach, shape = RoundedCornerShape(20.dp)) {
                                Text(
                                    text = m.category,
                                    color = PrimaryOrange,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        if (m.area.isNotEmpty()) {
                            Surface(color = Color(0xFFF0F0F0), shape = RoundedCornerShape(20.dp)) {
                                Text(
                                    text = "🌍 ${m.area}",
                                    fontSize = 12.sp,
                                    color = Color.DarkGray,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    // --- Favourite Button ---
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { viewModel.toggleFavourite(m) },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isFav) Color(0xFFFFEBEB) else PrimaryOrange
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            tint = if (isFav) Color.Red else Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isFav) "Saved to Favourites" else "Save to Favourites",
                            color = if (isFav) Color.Red else Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // --- Ingredients ---
                    if (m.ingredients.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("Ingredients", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))

                        m.ingredients.forEachIndexed { index, ingredient ->
                            if (ingredient.name.isNotBlank()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Number badge
                                    Surface(
                                        shape = CircleShape,
                                        color = SoftPeach,
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "${index + 1}",
                                                color = PrimaryOrange,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    // Ingredient name
                                    Text(
                                        text = ingredient.name,
                                        fontSize = 14.sp,
                                        color = Color.DarkGray,
                                        modifier = Modifier.weight(1f)
                                    )
                                    // Measure on the right
                                    if (ingredient.measure.isNotBlank()) {
                                        Text(
                                            text = ingredient.measure,
                                            fontSize = 13.sp,
                                            color = PrimaryOrange,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                if (index < m.ingredients.size - 1) {
                                    Divider(color = Color(0xFFF0F0F0))
                                }
                            }
                        }
                    }

                    // --- Instructions ---
                    if (m.instructions.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("Instructions", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            color = Color(0xFFFAFAFA),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = m.instructions,
                                fontSize = 14.sp,
                                lineHeight = 24.sp,
                                color = Color.DarkGray,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        } ?: run {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("", fontSize = 60.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Recipe not found", fontSize = 18.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.popBackStack() },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                    ) {
                        Text("Go Back")
                    }
                }
            }
        }
    }
}