package com.example.recipefinder.ui.onboarding

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.recipefinder.R

val PrimaryOrange = Color(0xFFF79327)
val SoftPeach = Color(0xFFFFF3E0)
private val DeepBrown = Color(0xFF1A0800)
private val WarmWhite = Color(0xFFFFFBF7)


private val foodImages = listOf(
    "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=400&q=80",
    "https://images.unsplash.com/photo-1567620905732-2d1ec7ab7445?w=400&q=80",
    "https://images.unsplash.com/photo-1540189549336-e6e99c3679fe?w=400&q=80",
    "https://images.unsplash.com/photo-1476224203421-9ac39bcb3327?w=400&q=80",
)

@Composable
fun OnboardingScreen(navController: NavController) {


    val infiniteTransition = rememberInfiniteTransition(label = "float")
    val floatAnim by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 10f,//starts at 0  and gose to 10f
        animationSpec = infiniteRepeatable(
            tween(2000, easing = FastOutSlowInEasing),//takes 2000ms (2 seconds) to complete
            RepeatMode.Reverse//goes 0→10 then reverses 10→0
        ), label = "float"
    )

    Box(
        //Modifier is how design  style and position any composable. It controls size, padding, background, shape, clicks, and more.  concept in jackpack compose
        modifier = Modifier
            .fillMaxSize()
            .background(WarmWhite)
    ) {

        Box(
            modifier = Modifier
                .size(300.dp)
                .offset(x = (-60).dp, y = (-60).dp)
                .background(
                    Brush.radialGradient(listOf(PrimaryOrange.copy(alpha = 0.12f), Color.Transparent)),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.TopEnd)
                .offset(x = 40.dp, y = 80.dp)
                .background(
                    Brush.radialGradient(listOf(Color(0xFFFFD580).copy(alpha = 0.2f), Color.Transparent)),
                    CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(52.dp))

            // LOGO app
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = PrimaryOrange,
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            painter = painterResource(R.drawable.logo),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .padding(7.dp)
                                .fillMaxSize()
                        )
                    }
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    "Culina",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DeepBrown
                )
            }

            Spacer(Modifier.height(36.dp))

            // ── HERO IMAGE GRID ───────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            ) {

                Surface(
                    shape = RoundedCornerShape(32.dp),
                    shadowElevation = 16.dp,
                    modifier = Modifier
                        .width(200.dp)
                        .height(260.dp)
                        .align(Alignment.CenterStart)
                ) {
                    AsyncImage(//AsyncImage =loads an image from the internet and displays it.
                        model = foodImages[0],
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Gradient overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    0.6f to Color.Transparent,
                                    1f to Color.Black.copy(alpha = 0.4f)
                                )
                            )
                    )
                }


                Surface(
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 12.dp,
                    modifier = Modifier
                        .width(140.dp)
                        .height(130.dp)
                        .align(Alignment.TopEnd)
                        .offset(y = floatAnim.dp)
                ) {
                    AsyncImage(
                        model = foodImages[1],
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }


                Surface(
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 12.dp,
                    modifier = Modifier
                        .width(140.dp)
                        .height(120.dp)
                        .align(Alignment.BottomEnd)
                        .offset(y = (-floatAnim).dp)
                ) {
                    AsyncImage(
                        model = foodImages[2],
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Floating badge
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = 12.dp, y = (-8).dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.star_on),
                            contentDescription = null,
                            tint = PrimaryOrange,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            "10K+ Recipes",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepBrown
                        )
                    }
                }
            }

            Spacer(Modifier.height(36.dp))


            Surface(
                color = SoftPeach,
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    "YOUR CULINARY JOURNEY",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryOrange,
                    letterSpacing = 1.sp
                )
            }

            Spacer(Modifier.height(16.dp))


            Text(
                text = buildAnnotatedString {
                    append("Master the Art of\n")
                    withStyle(SpanStyle(color = PrimaryOrange)) { append("Flavorful") }
                    append(" Cooking")
                },
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                lineHeight = 42.sp,
                color = DeepBrown
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Explore thousands of recipes tailored\nto your taste and lifestyle.",
                textAlign = TextAlign.Center,
                color = Color(0xFF8A7060),
                fontSize = 15.sp,
                lineHeight = 22.sp
            )

            Spacer(Modifier.weight(1f))

            // ── CTA BUTTON ────────────────────────────────────────
            Button(
                onClick = { navController.navigate("onboarding2") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                shape = RoundedCornerShape(20.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Get Started", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                    Icon(
                        painter = painterResource(R.drawable.arrow_up_float),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // ── DOTS ─────────────────────────────────────────────
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(Modifier.size(24.dp, 8.dp).clip(CircleShape).background(PrimaryOrange))
                Box(Modifier.size(8.dp).clip(CircleShape).background(Color(0xFFDDD0C8)))
                Box(Modifier.size(8.dp).clip(CircleShape).background(Color(0xFFDDD0C8)))
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
fun OnboardingScreen2(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "float2")
    val floatAnim by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 8f,
        animationSpec = infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "float2"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmWhite)
    ) {
        // Top background gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(380.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF2C1208), Color(0xFF5C2D11), Color(0xFFD4622A), WarmWhite)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(52.dp))

            // Logo on dark bg
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.2f), modifier = Modifier.size(38.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(painter = painterResource(R.drawable.logo), contentDescription = null, tint = Color.White, modifier = Modifier.padding(7.dp).fillMaxSize())
                    }
                }
                Spacer(Modifier.width(10.dp))
                Text("Culina", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            }

            Spacer(Modifier.height(28.dp))

            // ── STACKED FOOD IMAGES ───────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentAlignment = Alignment.Center
            ) {
                // Back card (rotated)
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .width(180.dp)
                        .height(200.dp)
                        .offset(x = 60.dp, y = floatAnim.dp)
                        .rotate(-8f)
                ) {
                    AsyncImage(model = foodImages[3], contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
                // Front card
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 20.dp,
                    modifier = Modifier
                        .width(180.dp)
                        .height(200.dp)
                        .offset(x = (-30).dp)
                        .rotate(4f)
                ) {
                    AsyncImage(model = foodImages[0], contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }

                // Floating rating pill
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    shadowElevation = 8.dp,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-8).dp, y = (-floatAnim).dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        repeat(5) {
                            Icon(painter = painterResource(R.drawable.star_on), contentDescription = null, tint = PrimaryOrange, modifier = Modifier.size(12.dp))
                        }
                        Spacer(Modifier.width(4.dp))
                        Text("4.9", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = DeepBrown)
                    }
                }
            }

            Spacer(Modifier.height(36.dp))

            // ── HEADLINE ─────────────────────────────────────────
            Text(
                "Cook Like a Pro",
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DeepBrown,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "Everything you need in one place",
                fontSize = 15.sp,
                color = Color(0xFF8A7060),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(28.dp))

            // ── FEATURE CARDS ─────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                FeatureItem(Icons.Default.Search, "Smarter Search", "Find any recipe in seconds")
                FeatureItem(Icons.Default.FavoriteBorder, "Your Favourites", "Save & organize your meals")
                FeatureItem(Icons.Default.RestaurantMenu, "Step-by-Step", "Expert chef guidance")
            }

            Spacer(Modifier.weight(1f))

            // ── CTA ───────────────────────────────────────────────
            Button(
                onClick = { navController.navigate("home") },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                shape = RoundedCornerShape(20.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Text("Start Cooking", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
            }

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(Modifier.size(8.dp).clip(CircleShape).background(Color(0xFFDDD0C8)))
                Box(Modifier.size(24.dp, 8.dp).clip(CircleShape).background(PrimaryOrange))
                Box(Modifier.size(8.dp).clip(CircleShape).background(Color(0xFFDDD0C8)))
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
fun FeatureItem(icon: ImageVector, title: String, desc: String) {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = SoftPeach,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.size(50.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, null, tint = PrimaryOrange, modifier = Modifier.size(24.dp))
                }
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = DeepBrown)
                Text(desc, fontSize = 12.sp, color = Color(0xFF8A7060))
            }
        }
    }
}