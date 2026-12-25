package com.veyra.music

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101010)
private val SurfaceDark = Color(0xFF1C1C1C)
private val Accent = Color(0xFFFF6A22)
private val TextMain = Color(0xFFF5F5F5)
private val TextMuted = Color(0xFF999999)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VeyraMusicApp()
        }
    }
}

@Composable
fun VeyraMusicApp() {
    var searchText by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf("خانه") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = SurfaceDark
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = SurfaceDark,
                    contentColor = TextMain
                ) {
                    listOf("خانه", "جست‌وجو", "کتابخانه").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Text(
                                    when (tab) {
                                        "خانه" -> "⌂"
                                        "جست‌وجو" -> "⌕"
                                        else -> "♫"
                                    },
                                    fontSize = 23.sp
                                )
                            },
                            label = { Text(tab) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Accent,
                                indicatorColor = Accent.copy(alpha = 0.15f),
                                unselectedTextColor = TextMuted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                item {
                    Spacer(Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "VEYRA",
                                color = TextMain,
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp
                            )
                            Text(
                                "MUSIC",
                                color = Accent,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 4.sp
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(SurfaceDark, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("♫", color = Accent, fontSize = 22.sp)
                        }
                    }
                }

                item {
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text("جست‌وجوی آهنگ، هنرمند یا ریمیکس...")
                        },
                        leadingIcon = {
                            Text("⌕", color = Accent, fontSize = 25.sp)
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Accent,
                            unfocusedBorderColor = Color(0xFF383838),
                            focusedTextColor = TextMain,
                            unfocusedTextColor = TextMain,
                            cursorColor = Accent
                        )
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            "موسیقی بدون مرز",
                            color = TextMain,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "آهنگ‌های تازه و صداهای مستقل را کشف کن.",
                            color = TextMuted,
                            fontSize = 14.sp
                        )
                    }
                }

                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(155.dp)
                            .background(
                                Accent.copy(alpha = 0.16f),
                                RoundedCornerShape(22.dp)
                            )
                            .padding(20.dp)
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(9.dp)
                        ) {
                            Text(
                                "DISCOVER YOUR SOUND",
                                color = Accent,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )
                            Text(
                                "دنیای جدیدی از موسیقی",
                                color = TextMain,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "به‌زودی با اتصال به SoundCloud",
                                color = TextMuted,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                item {
                    Text(
                        "شروع کشف موسیقی",
                        color = TextMain,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(SurfaceDark, RoundedCornerShape(18.dp))
                            .padding(18.dp)
                    ) {
                        Text(
                            "هنوز آهنگی بارگذاری نشده است.\nبا راه‌اندازی جست‌وجوی آنلاین، نتایج موسیقی اینجا نمایش داده می‌شوند.",
                            color = TextMuted,
                            fontSize = 14.sp,
                            lineHeight = 24.sp
                        )
                    }
                }

                item {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "VEYRA MUSIC  •  VERSION 1.0",
                        color = TextMuted,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(Modifier.height(15.dp))
                }
            }
        }
    }
}
