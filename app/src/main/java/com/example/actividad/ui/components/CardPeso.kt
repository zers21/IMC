package com.example.actividad.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable

fun cardParaPeso () {
    OutlinedCard  (
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        border = BorderStroke(width = 1.dp, Color.Black),
        modifier = Modifier.size(width = 100.dp, height = 100.dp)
    )
    {
        Row (modifier = Modifier.fillMaxSize()){
            Box(
                modifier = Modifier.fillMaxSize().background(Color.White).weight(weight = 1f),
                contentAlignment = Alignment.Center) {
                IconButton(onClick = {},) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                        contentDescription = null
                    )
                }
            }
        Box(modifier = Modifier.fillMaxSize().background(Color.White).weight(weight = 2f),
            contentAlignment = Alignment.Center){
            Row (modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically)
            {
                Text(text = "80", fontSize = 15.sp)
                Text(text = "kg", fontSize = 10.sp)
            }
        }
        Box(modifier = Modifier.fillMaxSize().background(Color.White).weight(weight = 1f),
            contentAlignment = Alignment.Center) {
            IconButton(onClick = onI,) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                    contentDescription = null
                )
            }
        }
        }
    }
}