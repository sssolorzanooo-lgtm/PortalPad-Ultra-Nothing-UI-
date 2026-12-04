package com.portalpad.app.ui.theme

import androidx.compose.ui.graphics.Color

// Nothing OS Palette: Pure AMOLED Black, Matte Charcoal surfaces, Signature Nothing Red,
// Crisp White, and Neutral Zinc/Graphite grays.
// "Ab*" tokens drive external display overlays; "Phone*" tokens drive phone UI surfaces.

val NothingBlack = Color(0xFF000000)
val NothingWhite = Color(0xFFFFFFFF)
val NothingRed = Color(0xFFD71921)
val NothingRedBright = Color(0xFFFF2A32)
val NothingRedDim = Color(0xFF4A0D10)
val NothingBorder = Color(0xFF2A2A2E)
val NothingBorderSubtle = Color(0xFF1E1E22)

// ── External Display / Overlay Palette ──────────────────────────────────────
val AbBackground = Color(0xFF000000)        // pure AMOLED black
val AbSurface = Color(0xFF121214)           // matte charcoal (cards, bars, panels)
val AbSurfaceVariant = Color(0xFF1A1A1D)    // secondary charcoal container
val AbSurfaceElevated = Color(0xFF242428)   // elevated tiles, buttons

val AbPrimary = Color(0xFFD71921)           // Nothing Red
val AbPrimaryBright = Color(0xFFFF2A32)     // high-visibility Nothing Red
val AbPrimaryDim = Color(0xFF4A0D10)        // deep red border / subtle container

val AbAccent = Color(0xFFFF2A32)            // Nothing Red accent
val AbAccentSoft = Color(0xFFE4E4E7)        // crisp light silver-white highlight

val AbOnSurface = Color(0xFFFFFFFF)         // pure white primary text
val AbOnSurfaceMuted = Color(0xFFA1A1AA)    // cool zinc gray secondary text
val AbOnSurfaceDim = Color(0xFF63636B)      // graphite tertiary / inactive

val AbGridLine = Color(0xFF222226)          // subtle hairline grid
val AbDanger = Color(0xFFFF2A32)            // alert red
val AbMicTint = Color(0xFF2B1012)           // dark charcoal-red mic button at rest
val AbClearTint = Color(0xFF2B1012)         // dark charcoal-red clear button
val AbClearIcon = Color(0xFFE4E4E7)         // crisp white-silver glyph
val AbWarning = Color(0xFFFF2A32)           // Nothing Red indicator
val AbSuccess = Color(0xFFFFFFFF)           // pure white ready/active indicator
val AbTeal = Color(0xFFD4D4D8)              // neutral silver-gray secondary slot
val AbTabActive = AbPrimary
val AbTabInactive = AbOnSurfaceDim

// ── Phone App Palette ───────────────────────────────────────────────────────
val PhoneBackground = Color(0xFF000000)        // pure AMOLED black
val PhoneSurface = Color(0xFF121214)           // primary matte charcoal card / top bar / sheet
val PhoneSurfaceVariant = Color(0xFF1A1A1D)    // secondary charcoal container / input well
val PhoneSurfaceElevated = Color(0xFF242428)   // elevated charcoal tiles, paddles, buttons

val PhonePrimary = Color(0xFFD71921)           // signature Nothing Red
val PhonePrimaryBright = Color(0xFFFF2A32)     // bright Nothing Red for dark backgrounds
val PhonePrimaryDim = Color(0xFF4A0D10)        // deep crimson container / subtle borders

val PhoneAccent = Color(0xFFFF2A32)            // vivid Nothing Red accent
val PhoneAccentSoft = Color(0xFFE4E4E7)        // crisp silver-white highlight

val PhoneOnSurface = Color(0xFFFFFFFF)         // pure white primary text
val PhoneOnSurfaceMuted = Color(0xFFA1A1AA)    // readable zinc gray secondary text
val PhoneOnSurfaceDim = Color(0xFF63636B)      // graphite tertiary / inactive controls

val PhoneGridLine = Color(0xFF222226)          // subtle hairline grid
val PhoneDanger = Color(0xFFFF2A32)            // alert / destructive red
val PhoneMicTint = Color(0xFF2B1012)           // dark charcoal-red mic button at rest
val PhoneClearTint = Color(0xFF2B1012)         // dark charcoal-red clear button at rest
val PhoneClearIcon = Color(0xFFE4E4E7)         // crisp silver-white glyph
val PhoneWarning = Color(0xFFFF2A32)           // Nothing Red attention/warning
val PhoneSuccess = Color(0xFFFFFFFF)           // pure white active/ready state
val PhoneTeal = Color(0xFFD4D4D8)              // silver-gray secondary highlight
val PhoneNavPill = Color(0xFF1B1B1F)           // matte charcoal nav pill
val PhoneTabActive = PhonePrimary
val PhoneTabInactive = PhoneOnSurfaceDim
