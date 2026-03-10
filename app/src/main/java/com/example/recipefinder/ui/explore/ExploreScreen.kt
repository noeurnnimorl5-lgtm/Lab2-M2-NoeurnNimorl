package com.example.recipefinder.ui.explore

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.recipefinder.ui.viewmodel.MealViewModel


private val CreamBackground = Color(0xFFF9F6F2)
private val CardWhite = Color(0xFFFFFFFF)
private val BorderGray = Color(0xFFE8E8E8)
private val PrimaryOrange = Color(0xFFFF7A30)
private val OrangeLight = Color(0xFFFF9B55)
private val TextDark = Color(0xFF222222)
private val TextGray = Color(0xFF777777)

@Composable
fun ExploreScreen(
    navController: NavController,
    viewModel: MealViewModel = hiltViewModel()
) {
    val meals by viewModel.meals.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val favourites by viewModel.favourites.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        // --- Header Section ---
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "Explore",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
            Text(
                text = "${meals.size} recipes available",
                fontSize = 13.sp,
                color = TextGray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Search Bar
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CardWhite,
                border = BorderStroke(1.dp, BorderGray),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, null, tint = PrimaryOrange)
                    Spacer(modifier = Modifier.width(10.dp))
                    BasicTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        singleLine = true,
                        textStyle = LocalTextStyle.current.copy(color = TextDark, fontSize = 15.sp),
                        modifier = Modifier.fillMaxWidth(),
                        decorationBox = { innerTextField ->
                            if (searchQuery.isEmpty()) {
                                Text("Search recipes...", color = TextGray)
                            }
                            innerTextField()
                        }
                    )
                }
            }
        }

        // --- Category Chips Section ---
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            val categoryNames = listOf("All") + categories.map { it.name }

            items(categoryNames) { category ->
                val selected = category == selectedCategory

                val backgroundModifier = if (selected) {
                    Modifier.background(Brush.horizontalGradient(listOf(PrimaryOrange, OrangeLight)))
                } else {
                    Modifier.background(CardWhite)
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .then(backgroundModifier)
                        .border(
                            1.dp,
                            if (selected) Color.Transparent else BorderGray,
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { selectedCategory = category }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = category,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (selected) Color.White else TextGray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrimaryOrange)
            }
        } else {
            val filteredMeals = meals.filter { meal ->
                val matchCategory = selectedCategory == "All" || meal.category == selectedCategory
                val matchSearch = meal.name.contains(searchQuery, true)
                matchCategory && matchSearch
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredMeals) { meal ->
                    val isFav = favourites.any { it.id == meal.id }

                    Surface(
                        onClick = { navController.navigate("detail/${meal.id}") },
                        shape = RoundedCornerShape(16.dp),
                        color = CardWhite,
                        border = BorderStroke(1.dp, BorderGray)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = meal.imageUrl,
                                contentDescription = meal.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = meal.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = TextDark,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row {
                                    Text(meal.category, fontSize = 11.sp, color = PrimaryOrange)
                                    Text(" • ${meal.area}", fontSize = 11.sp, color = TextGray)
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isFav) PrimaryOrange.copy(alpha = 0.15f) else Color(
                                            0xFFF2F2F2
                                        )
                                    )
                                    .clickable { viewModel.toggleFavourite(meal) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isFav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = null,
                                    tint = if (isFav) PrimaryOrange else TextGray
                                )
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}