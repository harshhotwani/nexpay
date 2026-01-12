package com.example.nexpay.presentation.components

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.nexpay.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonToolBar(onMenuClick: () -> Unit) {
    TopAppBar(
        title = { /*Text(title)*/ },
        modifier = Modifier.shadow(
            elevation = 12.dp,
            spotColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
        ),
        navigationIcon = {
            IconButton(onClick  = onMenuClick ) {
                Icon(Icons.Default.Menu, contentDescription = null)
            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Wifi,
                    contentDescription = null,
                )

            }
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = Color.Blue
                )

            }
            IconButton(onClick = { }) {
                Image(
                    painter = painterResource(id = R.drawable.girl_img),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            }

        }
    )
}