package com.example.recipefinder.ui.favourites

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.recipefinder.data.model.toMeal
import com.example.recipefinder.ui.viewmodel.MealViewModel

// Re-using the colors from your common theme or previous screens
private val PrimaryOrange = Color(0xFFFF7A30)
private val SoftPeach = Color(0xFFFFE5B4)

@Composable
fun FavouritesScreen(
    navController: NavController,
    viewModel: MealViewModel = hiltViewModel()
) {
    val favourites by viewModel.favourites.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // --- Header ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "My Favourites",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            if (favourites.isNotEmpty()) {
                Surface(
                    color = SoftPeach,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "${favourites.size} saved",
                        color = PrimaryOrange,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Empty State ---
        if (favourites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("🍽️", fontSize = 72.sp)
                    Text(
                        text = "No favourites yet!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                    Text(
                        text = "Tap ♥ on any recipe to save it here",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { navController.navigate("explore") }, // Changed "home" to "explore" to match your screen naming
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Explore Recipes", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            // --- Favourites List ---
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = favourites,
                    key = { it.id }
                ) { fav ->
                    Surface(
                        onClick = { navController.navigate("detail/${fav.id}") },
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE8E8E8))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // --- REAL API IMAGE ---
                            AsyncImage(
                                model = fav.imageUrl, // Uses the URL from the database
                                contentDescription = fav.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            // Meal info
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = fav.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    maxLines = 1,
                                    color = Color(0xFF222222)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (fav.category.isNotEmpty()) {
                                        Text(
                                            text = fav.category,
                                            color = PrimaryOrange,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                    if (fav.area.isNotEmpty()) {
                                        Text(
                                            text = "• ${fav.area}",
                                            fontSize = 11.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                            }

                            // Delete button
                            IconButton(
                                onClick = { viewModel.toggleFavourite(fav.toMeal()) }
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFFFEBEB),
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Remove",
                                            tint = Color.Red,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Bottom padding for navigation bars
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}