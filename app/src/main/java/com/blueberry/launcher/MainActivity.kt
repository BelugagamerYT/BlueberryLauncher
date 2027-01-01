package com.blueberry.launcher

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.blueberry.launcher.mods.ModuleCatalog
import com.blueberry.launcher.mods.ModuleCategory
import com.blueberry.launcher.mods.ModuleReadiness

private val Ink = Color(0xFF101521)
private val Glass = Color(0x20FFFFFF)
private val Stroke = Color(0x42FFFFFF)
private val Blue = Color(0xFF83B8FF)
private val Violet = Color(0xFFB7A2FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BlueberryApp() }
    }
}

@Composable
private fun BlueberryApp() {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences("blueberry_preferences", android.content.Context.MODE_PRIVATE)
    }
    var page by remember { mutableStateOf("Home") }
    var glassEnabled by remember { mutableStateOf(preferences.getBoolean("liquid_glass", true)) }
    var animations by remember { mutableStateOf(preferences.getBoolean("motion_effects", true)) }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Color(0xFF202A3B), primary = Blue,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Box(Modifier.fillMaxSize().background(
            Brush.linearGradient(listOf(Color(0xFF17243A), Ink, Color(0xFF292044)))
        )) {
            Box(Modifier.offset((-55).dp, 70.dp).size(220.dp)
                .background(Blue.copy(alpha=.18f), RoundedCornerShape(120.dp)).blur(55.dp))
            Box(Modifier.align(Alignment.BottomEnd).offset(55.dp, 25.dp).size(240.dp)
                .background(Violet.copy(alpha=.18f), RoundedCornerShape(140.dp)).blur(65.dp))
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal=22.dp, vertical=18.dp),
                    verticalAlignment=Alignment.CenterVertically) {
                    AsyncImage(
                        model = "https://blueberryclient.com/logo.png",
                        contentDescription = "Blueberry Client official logo",
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("BLUEBERRY CLIENT", fontSize=21.sp, fontWeight=FontWeight.Black,
                            letterSpacing=3.sp, color=Color.White)
                        Text("MINECRAFT BEDROCK", fontSize=10.sp, letterSpacing=2.sp,
                            color=Blue)
                    }
                }
                Box(Modifier.fillMaxSize()) {
                    AnimatedContent(
                        targetState = page,
                        modifier = Modifier.fillMaxSize(),
                        transitionSpec = {
                            (fadeIn() + slideInVertically { it / 24 }) togetherWith
                                (fadeOut() + slideOutVertically { -it / 32 })
                        },
                        label = "blueberry-page-transition"
                    ) { target ->
                        when(target) {
                            "Home" -> HomePage()
                            "Mods" -> ModsPage()
                            else -> SettingsPage(
                                glassEnabled,
                                { value ->
                                    glassEnabled = value
                                    preferences.edit().putBoolean("liquid_glass", value).apply()
                                },
                                animations,
                                { value ->
                                    animations = value
                                    preferences.edit().putBoolean("motion_effects", value).apply()
                                }
                            )
                        }
                    }
                    GlassNavigationBar(
                        selected = page,
                        onSelect = { page = it },
                        modifier = Modifier.align(Alignment.BottomCenter)
                            .padding(horizontal = 26.dp, vertical = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GlassNavigationBar(
    selected: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(32.dp)
    Row(
        modifier
            .fillMaxWidth()
            .shadow(22.dp, shape, ambientColor = Blue.copy(alpha = .16f))
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xD9344058), Color(0xC91A2335))
                )
            )
            .border(1.dp, Color.White.copy(alpha = .24f), shape)
            .padding(6.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        listOf("Home", "Mods", "Settings").forEach { item ->
            val active = selected == item
            val tint = if (active) Color.White else Color.White.copy(alpha = .66f)
            val icon = when(item) {
                "Home" -> Icons.Rounded.Home
                "Mods" -> Icons.Rounded.Extension
                else -> Icons.Rounded.Settings
            }
            Row(
                Modifier.weight(1f)
                    .clip(RoundedCornerShape(26.dp))
                    .background(
                        if (active) Brush.verticalGradient(
                            listOf(Color(0xFF8ABEFF).copy(alpha = .38f), Color(0xFFB49BFF).copy(alpha = .24f))
                        ) else Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                    )
                    .clickable { onSelect(item) }
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, contentDescription = item, tint = tint, modifier = Modifier.size(19.dp))
                Spacer(Modifier.width(7.dp))
                Text(item, color = tint, fontSize = 12.sp, fontWeight = if(active) FontWeight.SemiBold else FontWeight.Medium)
            }
        }
    }
}

@Composable
private fun GlassCard(modifier: Modifier=Modifier, content: @Composable ColumnScope.()->Unit) {
    val shape = RoundedCornerShape(26.dp)
    Column(
        modifier.fillMaxWidth()
            .shadow(18.dp, shape, ambientColor = Blue.copy(alpha = .10f), spotColor = Color.Black.copy(alpha = .22f))
            .clip(shape)
            .background(
                Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = .16f),
                        Color.White.copy(alpha = .055f),
                        Blue.copy(alpha = .035f),
                        Color.White.copy(alpha = .025f)
                    )
                ),
                shape
            )
            .border(1.dp, Stroke, shape)
            .padding(20.dp),
        content = content
    )
}

@Composable
private fun HomePage() {
    val context = LocalContext.current
    LazyColumn(Modifier.fillMaxSize().padding(horizontal=18.dp),
        contentPadding=PaddingValues(top=22.dp, bottom=112.dp),
        verticalArrangement=Arrangement.spacedBy(16.dp)) {
        item {
            GlassCard {
                Text("WELCOME BACK", color=Blue, fontSize=11.sp, letterSpacing=2.sp)
                Spacer(Modifier.height(10.dp))
                Text("Your worlds.\nYour way.", fontSize=32.sp, lineHeight=37.sp,
                    fontWeight=FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                Text("A fresh home for Minecraft Bedrock on Android.",
                    color=Color.White.copy(alpha=.72f))
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = {
                        val launchIntent = context.packageManager
                            .getLaunchIntentForPackage("com.mojang.minecraftpe")
                        if (launchIntent != null) {
                            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            context.startActivity(launchIntent)
                        } else {
                            Toast.makeText(
                                context,
                                "Minecraft Bedrock is not installed. Install it from Google Play first.",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Rounded.PlayArrow, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Launch")
                }
            }
        }
        item {
            GlassCard {
                Text("QUICK ACCESS", color=Blue, fontSize=11.sp, letterSpacing=2.sp)
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Extension, null, tint=Violet)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Native mods")
                        Text("Mod manager foundation coming next", color=Color.White.copy(alpha=.6f),
                            fontSize=12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModsPage() {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<ModuleCategory?>(null) }
    val visibleModules = ModuleCatalog.all.filter { module ->
        (selectedCategory == null || module.category == selectedCategory) &&
            (query.isBlank() || module.title.contains(query, true) ||
                module.summary.contains(query, true))
    }
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal=18.dp),
        contentPadding=PaddingValues(top=18.dp, bottom=112.dp),
        verticalArrangement=Arrangement.spacedBy(10.dp)
    ) {
        item {
            GlassCard {
                Text("MODULE CATALOG", color=Blue, fontSize=11.sp, letterSpacing=2.sp)
                Spacer(Modifier.height(8.dp))
                Text("Blueberry modules", fontSize=27.sp, fontWeight=FontWeight.Bold)
                Text("${ModuleCatalog.all.size} modules listed from the public Blueberry feature page.",
                    color=Color.White.copy(alpha=.72f), fontSize=13.sp)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value=query, onValueChange={query=it},
                    modifier=Modifier.fillMaxWidth(),
                    singleLine=true, label={Text("Search modules")},
                    leadingIcon={Icon(Icons.Rounded.Search, null)}
                )
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement=Arrangement.spacedBy(7.dp)) {
                    FilterChip(selected=selectedCategory==null, onClick={selectedCategory=null},
                        label={Text("All")})
                    ModuleCategory.entries.forEach { category ->
                        FilterChip(selected=selectedCategory==category,
                            onClick={selectedCategory=if(selectedCategory==category) null else category},
                            label={Text(category.name.lowercase().replaceFirstChar { it.uppercase() })})
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("These are feature targets, not finished or enabled mods. Each needs its own Android implementation and in-game testing.",
                    color=Color.White.copy(alpha=.62f), fontSize=12.sp)
            }
        }
        items(visibleModules, key={it.id}) { module ->
            GlassCard {
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(module.title, fontWeight=FontWeight.SemiBold, fontSize=16.sp)
                        Text(module.category.name.lowercase().replaceFirstChar { it.uppercase() },
                            color=Blue, fontSize=10.sp, letterSpacing=1.sp)
                    }
                    val readinessText = when(module.readiness) {
                        ModuleReadiness.CATALOGUED -> "Catalogued"
                        ModuleReadiness.ANDROID_BACKEND_REQUIRED -> "Needs Android backend"
                        ModuleReadiness.PLATFORM_RESEARCH_REQUIRED -> "Research required"
                    }
                    Surface(color=Color.White.copy(alpha=.10f), shape=RoundedCornerShape(50)) {
                        Text(readinessText, modifier=Modifier.padding(horizontal=9.dp, vertical=5.dp),
                            color=Color.White.copy(alpha=.82f), fontSize=10.sp)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(module.summary, color=Color.White.copy(alpha=.68f), fontSize=12.sp)
            }
        }
        if (visibleModules.isEmpty()) {
            item { Text("No modules match that search.", color=Color.White.copy(alpha=.7f)) }
        }
    }
}

@Composable
private fun SettingsPage(
    glass: Boolean, onGlass: (Boolean)->Unit,
    animations: Boolean, onAnimations: (Boolean)->Unit
) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal=18.dp),
        contentPadding=PaddingValues(top=20.dp, bottom=112.dp),
        verticalArrangement=Arrangement.spacedBy(14.dp)) {
        item {
            Text("Settings", fontSize=30.sp, fontWeight=FontWeight.Bold,
                modifier=Modifier.padding(start=4.dp, bottom=4.dp))
        }
        item {
            GlassCard {
                Text("APPEARANCE", color=Blue, fontSize=11.sp, letterSpacing=2.sp)
                SettingSwitch("Liquid Glass surfaces", "Translucent layered panels across the launcher.", glass, onGlass)
                HorizontalDivider(color=Stroke)
                SettingSwitch("Motion effects", "Subtle transitions and ambient motion.", animations, onAnimations)
            }
        }
        item {
            GlassCard {
                Text("GAME & MODS", color=Blue, fontSize=11.sp, letterSpacing=2.sp)
                Text("Native mod loading", fontWeight=FontWeight.SemiBold)
                Text("Planned through the public LeviLauncher / Preloader Android integration.",
                    color=Color.White.copy(alpha=.65f), fontSize=13.sp)
            }
        }
        item {
            GlassCard {
                Text("ABOUT", color=Blue, fontSize=11.sp, letterSpacing=2.sp)
                Text("Blueberry Client · 0.1.0")
                Text("Independent Android project. LeviLauncher attribution and Apache-2.0 notices will be included with the integrated upstream components.",
                    color=Color.White.copy(alpha=.65f), fontSize=12.sp)
            }
        }
    }
}

@Composable
private fun SettingSwitch(title: String, subtitle: String, checked: Boolean, onChecked: (Boolean)->Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical=12.dp), verticalAlignment=Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight=FontWeight.SemiBold)
            Text(subtitle, fontSize=12.sp, color=Color.White.copy(alpha=.62f))
        }
        Switch(checked=checked, onCheckedChange=onChecked)
    }
}
