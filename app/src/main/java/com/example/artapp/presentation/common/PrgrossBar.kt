package com.example.artapp.presentation.common

import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun ProgressBar(modifier: Modifier = Modifier) {
    CircularProgressIndicator(
        color = appColor,
        backgroundColor = appTextBg
    )
}