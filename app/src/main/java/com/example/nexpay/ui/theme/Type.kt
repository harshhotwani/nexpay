package com.example.nexpay.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.nexpay.R

// Set of Material typography styles to start with
val nexposOpenSans = FontFamily(
    Font(R.font.open_sans_regular, FontWeight.Normal),
    Font(R.font.open_sans_bold, FontWeight.Bold)
)

// Set of Material typography styles to start with
val nexposTypography = Typography(
    //Title (42.sp Bold) - Highest level display text
    titleLarge = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Bold,
        fontSize = 42.sp,
        lineHeight = 48.sp,
        letterSpacing = 0.sp
    ),
    //Large Display/Title (42.sp Normal) - Secondary high-level display text
    headlineLarge = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Normal,
        fontSize = 42.sp,
        lineHeight = 48.sp,
        letterSpacing = 0.sp
    ),
    //Section Title (24.sp Bold) - Smaller titles for content sections
    headlineSmall = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp
    ),
    //Buttons (18.sp Bold) - Primary text for interactive elements (Buttons, Tabs, etc.)
    labelLarge = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp
    ),
    //Body Text (18.sp Normal) - Main, large-sized body content
    bodyLarge = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp
    ),
    //Input field/Label (16.sp Normal) - Standard text for inputs and medium-sized body
    bodyMedium = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    ),
    //Small Text (12.sp Normal) - Fine print, captions, or supporting text
    bodySmall = TextStyle(
        fontFamily = nexposOpenSans,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.019).em
    ),
)
