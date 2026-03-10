package com.example.recipefinder.ui.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.recipefinder.R
import com.example.recipefinder.data.model.Category
import com.example.recipefinder.data.model.Meal
import com.example.recipefinder.ui.explore.ExploreScreen
import com.example.recipefinder.ui.favourites.FavouritesScreen
import com.example.recipefinder.ui.onboarding.PrimaryOrange
import com.example.recipefinder.ui.onboarding.SoftPeach
import com.example.recipefinder.ui.viewmodel.MealViewModel

// Design tokens
private val DeepBrown = Color(0xFF1A0A00)
private val WarmCream = Color(0xFFFFF8F0)
private val RichOrange = Color(0xFFFF6B2B)
private val GoldenYellow = Color(0xFFFFB347)
private val DarkCard = Color(0xFF2C1810)
private val MutedText = Color(0xFF8A7060)
private val LightSurface = Color(0xFFFFF3E8)

@Composable  //@Composable means this function draws UI
fun HomeScreen(
    navController: NavController,//navcontroll : the srceen can navigate to other screen
    viewModel: MealViewModel = hiltViewModel()//viewModel = hiltViewModel() means Hilt automatically creates and provides the ViewModel
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val meals by viewModel.meals.collectAsState()//list of meals from ViewModel  //collectAsState() watches the StateFlow
    val categories by viewModel.categories.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val randomMeal = remember(meals) { meals.randomOrNull() }

    Scaffold(//Scaffold is a layout template
        containerColor = WarmCream,
        bottomBar = {
            Surface(
                shadowElevation = 16.dp,
                color = Color.White,
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
            ) {
                NavigationBar(
                    containerColor = Color.Transparent,
                    tonalElevation = 0.dp,
                    modifier = Modifier.height(80.dp)
                              .padding(top = 12.dp)
                ) {
                    listOf(
                        Triple("Home", Icons.Filled.Home, Icons.Outlined.Home),
                        Triple("Explore", Icons.Filled.Explore, Icons.Outlined.Explore),
                        Triple("Saved", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder)
                    ).forEachIndexed { index, (label, filled, outlined) ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            label = {
                                Text(
                                    label,
                                    fontSize = 11.sp,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            icon = {
                                Box(
                                    modifier = if (selectedTab == index)
                                        Modifier
                                            .background(RichOrange.copy(alpha = 0.12f), CircleShape)
                                            .padding(horizontal = 16.dp, vertical = 6.dp )
                                    else
                                        Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = if (selectedTab == index) filled else outlined,
                                        contentDescription = label,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = RichOrange,
                                selectedTextColor = RichOrange,
                                unselectedIconColor = MutedText,
                                unselectedTextColor = MutedText,
                                indicatorColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> HomeTabContent(navController, meals, categories, randomMeal, isLoading, error, viewModel)
                1 -> ExploreScreen(navController = navController)
                2 -> FavouritesScreen(navController = navController)
            }
        }
    }
}

@Composable
fun HomeTabContent(
    navController: NavController,
    meals: List<Meal>,
    categories: List<Category>,
    randomMeal: Meal?,
    isLoading: Boolean,
    error: String?,
    viewModel: MealViewModel
) {
    val favourites by viewModel.favourites.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .verticalScroll(scrollState)
    ) {
        // ── HERO HEADER ──────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        ) {
            // Background image or gradient
            if (randomMeal != null && randomMeal.imageUrl.isNotEmpty()) {
                AsyncImage(
                    model = randomMeal.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF3D1C08), Color(0xFF7B3A1E), Color(0xFFD4622A))
                            )
                        )
                )
            }

            // Gradient overlay bottom → top
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0f to Color.Black.copy(alpha = 0.15f),
                            0.4f to Color.Black.copy(alpha = 0.3f),
                            1f to WarmCream
                        )
                    )
            )

            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Good morning 🌤️",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 13.sp
                    )
                    Text(
                        "What's cooking?",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.2f),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            painter = painterResource(id = R.drawable.star_on),
                            contentDescription = null,
                            tint = GoldenYellow,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            // Featured meal info at bottom of hero
            if (randomMeal != null) {
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 20.dp, end = 20.dp, bottom = 28.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = RichOrange,
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text(
                                "✨ Featured",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text(
                                randomMeal.category,
                                color = Color.White,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        randomMeal.name,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        onClick = { navController.navigate("detail/${randomMeal.id}") },
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                "View Recipe",
                                color = RichOrange,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Icon(
                                Icons.Default.ArrowForward,
                                contentDescription = null,
                                tint = RichOrange,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }
        }

        // ── BODY CONTENT ─────────────────────────────────────────
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {

            // Error
            error?.let {
                Spacer(Modifier.height(12.dp))
                Surface(
                    color = Color(0xFFFFEBEB),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "⚠️ $it",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            // ── CATEGORIES ───────────────────────────────────────
            PremiumSectionHeader("Categories", "See all")
            Spacer(Modifier.height(14.dp))
        }

        if (isLoading) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator(color = RichOrange) }
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories) { cat ->
                    PremiumCategoryChip(cat)
                }
            }
        }

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(32.dp))

            // ── POPULAR RECIPES ──────────────────────────────────
            PremiumSectionHeader("Popular Recipes", "See all")
            Spacer(Modifier.height(14.dp))
        }

        if (isLoading) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator(color = RichOrange) }
        } else if (meals.isEmpty()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🍽️", fontSize = 48.sp)
                Spacer(Modifier.height(8.dp))
                Text("No recipes yet", color = MutedText)
                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { viewModel.loadMeals() },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = RichOrange),
                    border = BorderStroke(1.5.dp, RichOrange),
                    shape = RoundedCornerShape(20.dp)
                ) { Text("Retry") }
            }
        } else {
            // Horizontal scroll cards (big format)
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(meals.take(8)) { _, meal ->
                    val isFav = favourites.any { it.id == meal.id }
                    PremiumMealCard(
                        meal = meal,
                        isFavourite = isFav,
                        onFavouriteClick = { viewModel.toggleFavourite(meal) },
                        onViewClick = { navController.navigate("detail/${meal.id}") }
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            // Quick list below
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                PremiumSectionHeader("Recently Added", "")
                Spacer(Modifier.height(14.dp))
                meals.drop(8).take(5).forEach { meal ->
                    val isFav = favourites.any { it.id == meal.id }
                    QuickMealRow(
                        meal = meal,
                        isFavourite = isFav,
                        onFavouriteClick = { viewModel.toggleFavourite(meal) },
                        onViewClick = { navController.navigate("detail/${meal.id}") }
                    )
                    Spacer(Modifier.height(12.dp))
                }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun PremiumSectionHeader(title: String, action: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = DeepBrown
        )
        if (action.isNotEmpty()) {
            Text(
                action,
                fontSize = 13.sp,
                color = RichOrange,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun PremiumCategoryChip(cat: Category) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Category image thumbnail
            Surface(
                shape = CircleShape,
                modifier = Modifier.size(36.dp),
                color = LightSurface
            ) {
                if (cat.thumb.isNotEmpty()) {
                    AsyncImage(
                        model = cat.thumb,
                        contentDescription = cat.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                    )
                } else {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.Restaurant,
                            null,
                            tint = RichOrange,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            Text(
                cat.name,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = DeepBrown
            )
        }
    }
}

@Composable
fun PremiumMealCard(
    meal: Meal,
    isFavourite: Boolean,
    onFavouriteClick: () -> Unit,
    onViewClick: () -> Unit
) {
    Surface(
        onClick = onViewClick,
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 8.dp,
        modifier = Modifier.width(220.dp)
    ) {
        Column {
            // Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) {
                if (meal.imageUrl.isNotEmpty()) {
                    AsyncImage(
                        model = meal.imageUrl,
                        contentDescription = meal.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    )
                } else {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(listOf(LightSurface, SoftPeach)),
                                RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) { Text("🍽️", fontSize = 48.sp) }
                }

                // Category badge
                Surface(
                    color = Color.White.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        meal.category,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = RichOrange,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                // Fav button
                Surface(
                    onClick = onFavouriteClick,
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.92f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isFavourite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = if (isFavourite) RichOrange else MutedText,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
            }

            // Info
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    meal.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = DeepBrown,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 20.sp
                )
                Spacer(Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        Icons.Default.Place,
                        null,
                        tint = MutedText,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(meal.area, fontSize = 12.sp, color = MutedText)
                }
            }
        }
    }
}

@Composable
fun QuickMealRow(
    meal: Meal,
    isFavourite: Boolean,
    onFavouriteClick: () -> Unit,
    onViewClick: () -> Unit
) {
    Surface(
        onClick = onViewClick,
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Thumbnail
            Surface(
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.size(64.dp),
                color = LightSurface
            ) {
                if (meal.imageUrl.isNotEmpty()) {
                    AsyncImage(
                        model = meal.imageUrl,
                        contentDescription = meal.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(14.dp))
                    )
                } else {
                    Box(contentAlignment = Alignment.Center) {
                        Text("🍽️", fontSize = 28.sp)
                    }
                }
            }

            Spacer(Modifier.width(14.dp))

            // Text
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    meal.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = DeepBrown,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        color = LightSurface,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            meal.category,
                            fontSize = 11.sp,
                            color = RichOrange,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        "• ${meal.area}",
                        fontSize = 11.sp,
                        color = MutedText
                    )
                }
            }

            // Fav
            IconButton(
                onClick = onFavouriteClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = if (isFavourite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = if (isFavourite) RichOrange else MutedText,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("See more >", fontSize = 12.sp, color = PrimaryOrange, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun MealCard(
    meal: Meal,
    isFavourite: Boolean,
    onFavouriteClick: () -> Unit,
    onViewClick: () -> Unit
) {
    PremiumMealCard(meal, isFavourite, onFavouriteClick, onViewClick)
}

@Composable
fun CenterText(txt: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text(txt) }
}