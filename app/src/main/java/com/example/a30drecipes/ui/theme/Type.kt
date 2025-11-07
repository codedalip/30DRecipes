package com.example.a30drecipes.ui.theme

import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.a30drecipes.R

val DancingScript = FontFamily(
    Font(R.font.dancingscript_bold, FontWeight.Bold),
    Font(R.font.dancingscript_semibold, FontWeight.SemiBold),
    Font(R.font.dancingscript_medium, FontWeight.Medium),
    Font(R.font.dancingscript_regular, FontWeight.Normal)
)
val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = DancingScript,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    displayMedium = TextStyle(
        fontFamily = DancingScript,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = 30.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = DancingScript,
        fontWeight = FontWeight.Medium,
        fontSize = 26.sp,
        lineHeight = 29.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = DancingScript,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp
    )
)