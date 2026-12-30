package com.blueberry.launcher.game

import android.view.KeyEvent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.blueberry.launcher.mods.ModuleCatalog
import com.blueberry.launcher.mods.ModuleReadiness

/**
 * Reusable keyboard controller for the game-host Activity.
 *
 * The Activity that owns the Minecraft surface must forward dispatchKeyEvent()
 * to this controller. Right Shift is consumed on key-down and key-up so it
 * does not leak into the game's normal keyboard handling.
 */
class RightShiftModMenuController(
    private val onToggleMenu: () -> Unit
) {
    fun dispatch(event: KeyEvent): Boolean {
        if (event.keyCode != KeyEvent.KEYCODE_SHIFT_RIGHT) return false

        return when (event.action) {
            KeyEvent.ACTION_DOWN -> {
                if (event.repeatCount == 0) onToggleMenu()
                true
            }
            KeyEvent.ACTION_UP -> true
            else -> false
        }
    }
}

/**
 * Liquid Glass overlay to be hosted above the Minecraft render surface.
 * The host owns [visible] state and wires the RightShiftModMenuController
 * callback to toggle it.
 */
@Composable
fun InGameModMenu(
    visible: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!visible) return

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.38f)),
        contentAlignment = Alignment.Center
    ) {
        // Soft ambient bloom behind the glass panel.
        Box(
            Modifier
                .width(360.dp)
                .height(520.dp)
                .blur(46.dp)
                .background(Color(0x5583B8FF), RoundedCornerShape(42.dp))
        )
        Column(
            modifier = Modifier
                .widthIn(min = 280.dp, max = 520.dp)
                .fillMaxWidth(0.88f)
                .heightIn(max = 680.dp)
                .background(
                    Brush.linearGradient(
                        listOf(
                            Color(0xE62A3548),
                            Color(0xE61A2333),
                            Color(0xE62B2441)
                        )
                    ),
                    RoundedCornerShape(30.dp)
                )
                .border(
                    1.dp,
                    Brush.linearGradient(
                        listOf(Color(0x99FFFFFF), Color(0x2283B8FF), Color(0x66B7A2FF))
                    ),
                    RoundedCornerShape(30.dp)
                )
                .padding(18.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "BLUEBERRY",
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.5.sp
                    )
                    Text(
                        "IN-GAME MOD MENU",
                        color = Color(0xFF9CC6FF),
                        fontSize = 10.sp,
                        letterSpacing = 1.8.sp
                    )
                }
                Surface(
                    color = Color.White.copy(alpha = 0.10f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        "RIGHT SHIFT",
                        color = Color.White.copy(alpha = 0.88f),
                        fontSize = 10.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
            Text(
                "MODULES",
                color = Color(0xFF9CC6FF),
                fontSize = 10.sp,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier.weight(1f, fill = false),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                items(ModuleCatalog.all, key = { it.id }) { module ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .background(
                                Color.White.copy(alpha = 0.065f),
                                RoundedCornerShape(14.dp)
                            )
                            .border(
                                1.dp,
                                Color.White.copy(alpha = 0.075f),
                                RoundedCornerShape(14.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                module.title,
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                module.category.name.lowercase()
                                    .replaceFirstChar { it.uppercase() },
                                color = Color.White.copy(alpha = 0.55f),
                                fontSize = 10.sp
                            )
                        }
                        val state = when (module.readiness) {
                            ModuleReadiness.CATALOGUED -> "Planned"
                            ModuleReadiness.ANDROID_BACKEND_REQUIRED -> "Backend needed"
                            ModuleReadiness.PLATFORM_RESEARCH_REQUIRED -> "Research"
                        }
                        Text(
                            state,
                            color = Color(0xFFB9D5FF),
                            fontSize = 9.sp
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "Press Right Shift to close",
                color = Color.White.copy(alpha = 0.58f),
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}
