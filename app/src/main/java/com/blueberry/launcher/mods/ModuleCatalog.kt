package com.blueberry.launcher.mods

/**
 * Independent Android feature inventory based on the public feature names on
 * blueberryclient.com. This contains no Blueberry Client implementation code.
 *
 * A listed feature is not claimed to work until an Android implementation and
 * in-game validation exist. Windows injection, Windows APIs, and proprietary
 * service backends are not treated as portable Android features.
 */
enum class ModuleReadiness {
    CATALOGUED,
    ANDROID_BACKEND_REQUIRED,
    PLATFORM_RESEARCH_REQUIRED
}

enum class ModuleCategory {
    PERFORMANCE, GAMEPLAY, HUD, VISUALS, SOCIAL, CONTENT, INPUT, UTILITY
}

data class ModuleSpec(
    val id: String,
    val title: String,
    val category: ModuleCategory,
    val summary: String,
    val readiness: ModuleReadiness
)

object ModuleCatalog {
    val all: List<ModuleSpec> = listOf(
        ModuleSpec("replay", "Replay", ModuleCategory.CONTENT, "Capture and review gameplay sessions.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("fps-boost", "FPS Boost", ModuleCategory.PERFORMANCE, "Optional performance and rendering optimizations.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("pack-switcher", "Pack Switcher", ModuleCategory.CONTENT, "Switch installed resource-pack profiles.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("proximity-chat", "Proximity Chat", ModuleCategory.SOCIAL, "Nearby-player voice chat with explicit microphone permissions.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("schematics", "Schematics", ModuleCategory.CONTENT, "View and place-supported structure guides.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("cosmetics", "Cosmetics", ModuleCategory.VISUALS, "Client-side cosmetic appearance system.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("emotes", "Emotes", ModuleCategory.VISUALS, "Emote playback and presentation.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("toggle-sprint", "Toggle Sprint", ModuleCategory.GAMEPLAY, "Toggle sprint input while playing.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("fullbright", "Fullbright", ModuleCategory.VISUALS, "Adjust in-game brightness presentation.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("auto-hotbar", "Auto Hotbar", ModuleCategory.GAMEPLAY, "Configurable hotbar selection helper.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("closet", "Closet", ModuleCategory.VISUALS, "Manage cosmetic and appearance presets.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("keystrokes", "Keystrokes", ModuleCategory.HUD, "Show keyboard input on an in-game overlay.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("cps", "CPS", ModuleCategory.HUD, "Display clicks per second.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("fps", "FPS", ModuleCategory.HUD, "Display frame rate.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("zoom", "Zoom", ModuleCategory.GAMEPLAY, "Temporary camera zoom control.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("cps-cap", "CPS Cap", ModuleCategory.GAMEPLAY, "Optional input-rate limiter.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("dc-prevent", "DC Prevent", ModuleCategory.UTILITY, "Connection-stability helper; exact behavior requires research.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("item-counter", "Item Counter", ModuleCategory.HUD, "Display selected item counts.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("ping", "Ping", ModuleCategory.HUD, "Display network latency where available.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("list-players", "List Players", ModuleCategory.HUD, "Show players reported by the current session.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("time-changer", "Time Changer", ModuleCategory.VISUALS, "Client-side world-time presentation option.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("fog", "Fog", ModuleCategory.VISUALS, "Configure fog presentation.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("speed-display", "Speed Display", ModuleCategory.HUD, "Show player movement speed.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("reach-display", "Reach Display", ModuleCategory.HUD, "Visualize interaction distance for diagnostics.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("chunk-borders", "Chunk Borders", ModuleCategory.VISUALS, "Render chunk boundary guides.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("movable-scoreboard", "Movable Scoreboard", ModuleCategory.HUD, "Reposition the scoreboard overlay.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("movable-boss-bar", "Movable Boss Bar", ModuleCategory.HUD, "Reposition the boss-bar overlay.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("movable-chat", "Movable Chat", ModuleCategory.HUD, "Reposition the chat panel.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("coordinates", "Coordinates", ModuleCategory.HUD, "Display player coordinates.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("crosshair", "Crosshair", ModuleCategory.HUD, "Customize the center-screen reticle.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("minimal-view-bobbing", "Minimal View Bobbing", ModuleCategory.VISUALS, "Reduce camera bobbing.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("view-model", "View Model", ModuleCategory.VISUALS, "Adjust first-person hand presentation.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("fov-changer", "FOV Changer", ModuleCategory.VISUALS, "Configure field of view.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("scroll-wheel-disabler", "Scroll Wheel Disabler", ModuleCategory.INPUT, "Disable selected scroll-wheel actions.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("sensitivity-multiplier", "Sensitivity Multiplier", ModuleCategory.INPUT, "Apply a configurable input sensitivity multiplier.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("xp-info", "XP Info", ModuleCategory.HUD, "Display experience level and progress.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("block-outline", "Block Outline", ModuleCategory.VISUALS, "Customize targeted block outlines.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("projectile-scaler", "Projectile Scaler", ModuleCategory.VISUALS, "Adjust projectile visualization scale.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("low-fire", "Low Fire", ModuleCategory.VISUALS, "Reduce first-person fire overlay obstruction.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("post-processing", "Post Processing", ModuleCategory.VISUALS, "Optional post-processing effects.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("motion-blur", "Motion Blur", ModuleCategory.VISUALS, "Optional motion-blur effect.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("gui-scale", "GUI Scale", ModuleCategory.VISUALS, "Configure interface scaling.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("dark-mode", "Dark Mode", ModuleCategory.VISUALS, "Darken supported in-game interface surfaces.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("auto-sneak", "Auto Sneak", ModuleCategory.GAMEPLAY, "Configurable sneak input helper.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("freelook", "Freelook", ModuleCategory.GAMEPLAY, "Independent camera-look control.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("hive-utils", "Hive Utils", ModuleCategory.UTILITY, "Server-specific helper overlays; must respect server rules.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("hit-particles", "Hit Particles", ModuleCategory.VISUALS, "Customize hit particle presentation.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("debug-menu", "Debug Menu", ModuleCategory.UTILITY, "Expose safe diagnostic information.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("better-nametags", "Better Nametags", ModuleCategory.VISUALS, "Customize player name-tag presentation.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("armor-hud", "Armor HUD", ModuleCategory.HUD, "Display equipped armor status.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("hitboxes", "Hitboxes", ModuleCategory.VISUALS, "Show entity hitbox diagnostics.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("no-death-rotation", "No Death Rotation", ModuleCategory.VISUALS, "Change camera rotation on player death.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("skin-grabber", "Skin Grabber", ModuleCategory.CONTENT, "Save skins only where permitted and with user consent.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("left-hand", "Left Hand", ModuleCategory.VISUALS, "Mirror supported first-person hand presentation.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("null-movement", "Null Movement", ModuleCategory.INPUT, "Resolve opposing directional inputs.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("modern-keyboard-handling", "Modern Keyboard Handling", ModuleCategory.INPUT, "Improve physical keyboard input handling.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("hit-color", "Hit Color", ModuleCategory.VISUALS, "Customize hit feedback colors.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("client-side-hit-registration", "Client-side Hit Registration", ModuleCategory.GAMEPLAY, "Input/feedback diagnostics only; no server-side hit manipulation.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("snap-look", "Snap Look", ModuleCategory.INPUT, "Configurable camera snap-look input.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("movable-paper-doll", "Movable Paper Doll", ModuleCategory.HUD, "Move the player preview overlay.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("potion-hud", "Potion HUD", ModuleCategory.HUD, "Display active effect information.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("item-physics", "Item Physics", ModuleCategory.VISUALS, "Customize dropped-item presentation.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("crystal-optimizer", "Crystal Optimizer", ModuleCategory.PERFORMANCE, "Optimize supported crystal-related rendering.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("pack-display", "Pack Display", ModuleCategory.HUD, "Show active resource-pack information.", ModuleReadiness.ANDROID_BACKEND_REQUIRED),
        ModuleSpec("skybox-fix", "Skybox Fix", ModuleCategory.VISUALS, "Apply compatible sky rendering fixes.", ModuleReadiness.PLATFORM_RESEARCH_REQUIRED),
        ModuleSpec("center-cursor", "Center Cursor", ModuleCategory.INPUT, "Center a supported pointer/cursor.", ModuleReadiness.ANDROID_BACKEND_REQUIRED)
    )

    fun categories(): List<ModuleCategory> = ModuleCategory.entries
}
