package com.example.artapp.presentation.common

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun FavouriteScreenUi(artViewModel: ArtViewModel) {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        backgroundColor = appBgColor,
        topBar = {
            TopAppBar(
                backgroundColor = appTextBg,
                title = {
                    Text(text = "Favourite", fontWeight = FontWeight.Bold, color = Color.White)
                }
            )
        }
    ) { innerPadding ->
        Text(text = "FavouriteScreenUi")
    }
}