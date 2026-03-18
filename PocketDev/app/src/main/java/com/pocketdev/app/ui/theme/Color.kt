package com.pocketdev.app.ui.theme

import androidx.compose.ui.graphics.Color

// ============================================
// BRAND COLORS - GitHub Dark Theme Inspired
// ============================================

// Primary Brand Colors
val BrandPrimary = Color(0xFFFF7B61)        // Warm coral/orange - primary accent
val BrandSecondary = Color(0xFF238636)      // GitHub green - success/secondary
val BrandAccent = Color(0xFFA371F7)         // Purple - accent color
val BrandSuccess = Color(0xFF238636)        // Green - success states
val BrandWarning = Color(0xFFD29922)        // Yellow/amber - warning states
val BrandError = Color(0xFFF85149)          // Red - error states
val BrandInfo = Color(0xFF58A6FF)           // Blue - info states

// ============================================
// BACKGROUND COLORS
// ============================================

val BgPrimary = Color(0xFF0D1117)           // Main background - darkest
val BgSecondary = Color(0xFF161B22)         // Secondary background
val BgTertiary = Color(0xFF21262D)          // Tertiary background
val BgCanvas = Color(0xFF0D1117)            // Canvas/editor background
val BgOverlay = Color(0x800D1117)           // Overlay background with transparency

// ============================================
// SURFACE COLORS
// ============================================

val SurfacePrimary = Color(0xFF161B22)      // Primary surface - cards, panels
val SurfaceSecondary = Color(0xFF21262D)    // Secondary surface - elevated elements
val SurfaceTertiary = Color(0xFF30363D)     // Tertiary surface - highest elevation
val SurfaceHover = Color(0x26388BFD)        // Hover state with blue tint

// ============================================
// BORDER COLORS
// ============================================

val BorderPrimary = Color(0xFF30363D)       // Primary border
val BorderSecondary = Color(0xFF21262D)     // Secondary border
val BorderTertiary = Color(0xFF6E7681)      // Tertiary border - subtle
val BorderAccent = Color(0xFF388BFD)        // Accent border - focus states

// ============================================
// TEXT COLORS
// ============================================

val TextPrimary = Color(0xFFF0F6FC)         // Primary text - high contrast
val TextSecondary = Color(0xFF8B949E)       // Secondary text - medium contrast
val TextTertiary = Color(0xFF6E7681)        // Tertiary text - low contrast
val TextLink = Color(0xFF58A6FF)            // Link text
val TextPlaceholder = Color(0xFF484F58)     // Placeholder text

// ============================================
// SYNTAX HIGHLIGHTING COLORS - VS Code Dark+ Theme
// ============================================

// Keywords (def, class, if, else, for, etc.)
val SyntaxKeyword = Color(0xFFC586C0)       // Purple-ish for keywords

// Strings (text in quotes)
val SyntaxString = Color(0xFFCE9178)        // Orange-ish for strings

// Numbers (integers, floats)
val SyntaxNumber = Color(0xFFB5CEA8)        // Light green for numbers

// Comments (single line and multi-line)
val SyntaxComment = Color(0xFF6A9955)       // Green for comments

// Function names
val SyntaxFunction = Color(0xFFDCDCAA)      // Yellow for functions

// Variable names
val SyntaxVariable = Color(0xFF9CDCFE)      // Light blue for variables

// Type names (class names, type hints)
val SyntaxType = Color(0xFF4EC9B0)          // Teal for types

// Operators (+, -, *, /, =, etc.)
val SyntaxOperator = Color(0xFFD4D4D4)      // Light gray for operators

// Punctuation (brackets, parentheses, commas)
val SyntaxPunctuation = Color(0xFFD4D4D4)   // Light gray

// Tags (HTML/XML tags)
val SyntaxTag = Color(0xFF569CD6)           // Blue for tags

// Attributes (HTML attributes)
val SyntaxAttribute = Color(0xFF9CDCFE)     // Light blue for attributes

// Special (decorators, annotations)
val SyntaxSpecial = Color(0xFFC586C0)       // Purple for decorators

// Default text color
val SyntaxDefault = Color(0xFFD4D4D4)       // Default light gray

// Preprocessor (#include, import)
val SyntaxPreprocessor = Color(0xFFC586C0)  // Purple for preprocessor

// ============================================
// TERMINAL COLORS
// ============================================

val TerminalBg = Color(0xFF0D1117)
val TerminalOutput = Color(0xFFF0F6FC)
val TerminalError = Color(0xFFF85149)
val TerminalSuccess = Color(0xFF7EE787)
val TerminalWarning = Color(0xFFD29922)
val TerminalInfo = Color(0xFF58A6FF)
val TerminalPrompt = Color(0xFF58A6FF)

// ============================================
// AI/GRADIENT COLORS
// ============================================

val AiGradientStart = Color(0xFFFF7B61)
val AiGradientEnd = Color(0xFFA371F7)
val AiLoadingPrimary = Color(0xFFFF7B61)
val AiLoadingSecondary = Color(0xFFA371F7)
val AiGhostText = Color(0x808B949E)         // Ghost text with transparency

// ============================================
// CURSOR ANIMATION COLORS
// ============================================

val CursorPrimary = Color(0xFFF0F6FC)
val CursorSecondary = Color(0xFF58A6FF)
val CursorSelection = Color(0x26448AFC)     // Selection background

// ============================================
// DIFF VIEWER COLORS
// ============================================

val DiffAdditionBg = Color(0x1A238636)
val DiffAdditionLine = Color(0xFF238636)
val DiffDeletionBg = Color(0x1AF85149)
val DiffDeletionLine = Color(0xFFF85149)
val DiffModificationBg = Color(0x1AD29922)

// ============================================
// STATUS COLORS
// ============================================

val StatusOnline = Color(0xFF238636)
val StatusOffline = Color(0xFFF85149)
val StatusLoading = Color(0xFFD29922)

// ============================================
// LANGUAGE BADGE COLORS
// ============================================

val LangPython = Color(0xFF3572A5)
val LangJavaScript = Color(0xFFF7DF1E)
val LangHTML = Color(0xFFE34C26)
val LangCSS = Color(0xFF563D7C)
val LangJava = Color(0xFFB07219)
val LangCpp = Color(0xFFF34B7D)
val LangKotlin = Color(0xFF7F52FF)
val LangJSON = Color(0xFF292929)

// ============================================
// BUTTON COLORS
// ============================================

val ButtonPrimaryBg = Color(0xFF238636)
val ButtonPrimaryHover = Color(0xFF2EA043)
val ButtonSecondaryBg = Color(0xFF21262D)
val ButtonSecondaryHover = Color(0xFF30363D)
val ButtonDangerBg = Color(0xFFDA3633)
val ButtonDangerHover = Color(0xFFF85149)

// ============================================
// ANIMATION DURATIONS (in milliseconds)
// ============================================

// Cursor blink duration: 530ms (VS Code standard)
const val CURSOR_BLINK_DURATION_MS = 530

// Cursor position smoothing: 100ms
const val CURSOR_SMOOTH_DURATION_MS = 100

// Panel slide animation: 200ms
const val PANEL_SLIDE_DURATION_MS = 200

// Fade animation: 150ms
const val FADE_DURATION_MS = 150

// Scale animation: 200ms
const val SCALE_DURATION_MS = 200
