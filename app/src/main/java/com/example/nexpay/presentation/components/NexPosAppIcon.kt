package com.example.nexpay.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.nexpay.R

@Composable
fun NexPosAppIcon() {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(R.drawable.app_icon),
            contentDescription = "App Icon",
            tint = Color.Unspecified
        )
        Text(
            text = "Nexpay",
            style = MaterialTheme.typography.labelLarge
        )
        Text(
            text = "System",
            style = MaterialTheme.typography.bodySmall
        )
    }
}