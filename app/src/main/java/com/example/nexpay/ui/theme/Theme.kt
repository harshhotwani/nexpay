package com.nexpaystore.nexpos.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.example.nexpay.ui.theme.Black
import com.example.nexpay.ui.theme.GhostWhite
import com.example.nexpay.ui.theme.MediumGray
import com.example.nexpay.ui.theme.Red
import com.example.nexpay.ui.theme.White
import com.example.nexpay.ui.theme.nexposTypography

private val nexposLightColorScheme = lightColorScheme(
    primary = Red,
    onPrimary = White,
    primaryContainer = Red,
    onPrimaryContainer = White,

    secondary = GhostWhite,
    onSecondary = Black,

    tertiary = GhostWhite,
    onTertiary = Black,

    background = White,
    onBackground = Black,

    surface = White,
    onSurface = Black,
    surfaceVariant = GhostWhite,
    onSurfaceVariant = Black,

    error = Red,
    onError = White,
    errorContainer = Red,
    onErrorContainer = White,

    outline = Black,
    outlineVariant = MediumGray,
    inversePrimary = White,
    inverseSurface = Black,
    inverseOnSurface = White,

    scrim = Black.copy(alpha = 0.6f)
)

data class NexPosTextFieldTheme(
    val primary: TextFieldColors,
    val secondary: TextFieldColors,
    val shape: RoundedCornerShape = RoundedCornerShape(6.dp)
)

val LocalNexPosTextFieldTheme = staticCompositionLocalOf<NexPosTextFieldTheme> {
    error("No NexPosTextFieldTheme provided")
}

data class NexPosButtonStyles(
    val primaryColors: ButtonColors,
    val secondaryColors: ButtonColors,
    val primaryTextStyle: TextStyle,
    val secondaryTextStyle: TextStyle,
)

val LocalNexPosButtonStyles = staticCompositionLocalOf<NexPosButtonStyles> {
    error("No NexPosButtonStyles provided")
}

object NexposTheme {
    val textField: NexPosTextFieldTheme @Composable get() = LocalNexPosTextFieldTheme.current
    val button: NexPosButtonStyles @Composable get() = LocalNexPosButtonStyles.current
}

@Composable
fun NexposTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = nexposLightColorScheme
    val typography = nexposTypography

    val defaultTextFieldTheme = NexPosTextFieldTheme(
        primary = TextFieldDefaults.colors(
            focusedContainerColor = colorScheme.surface,
            unfocusedContainerColor = colorScheme.surface,
            disabledContainerColor = colorScheme.surfaceVariant,
            errorContainerColor = colorScheme.surface,
            focusedIndicatorColor = colorScheme.primary,
            unfocusedIndicatorColor = colorScheme.outline,
            disabledIndicatorColor = colorScheme.outlineVariant,
            errorIndicatorColor = colorScheme.error,
            focusedTextColor = colorScheme.onSurface,
            unfocusedTextColor = colorScheme.onSurface,
            disabledTextColor = colorScheme.outlineVariant,
            errorTextColor = colorScheme.onSurface,
            cursorColor = colorScheme.primary,
            errorCursorColor = colorScheme.error
        ),
        secondary = TextFieldDefaults.colors(
            focusedContainerColor = colorScheme.surfaceVariant,
            unfocusedContainerColor = colorScheme.surfaceVariant,
            focusedIndicatorColor = colorScheme.secondary,
            unfocusedIndicatorColor = colorScheme.outlineVariant,
            focusedTextColor = colorScheme.onSurfaceVariant,
            unfocusedTextColor = colorScheme.onSurfaceVariant,
            cursorColor = colorScheme.secondary
        )
    )

    val defaultButtonStyles = NexPosButtonStyles(
        primaryColors = ButtonDefaults.buttonColors(
            containerColor = colorScheme.primary,
            contentColor = colorScheme.onPrimary
        ),
        secondaryColors = ButtonDefaults.buttonColors(
            containerColor = colorScheme.surface,
            contentColor = colorScheme.onSurface
        ),
        primaryTextStyle = typography.labelLarge,
        secondaryTextStyle = typography.bodyLarge
    )

    CompositionLocalProvider(
        LocalNexPosButtonStyles provides defaultButtonStyles,
        LocalNexPosTextFieldTheme provides defaultTextFieldTheme
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            content = content
        )
    }
}
