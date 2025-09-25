package com.example.artapp.presentation.common

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.artapp.R
import com.example.artapp.data.modles.User
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun ArtistScreenUi(artViewModel: ArtViewModel) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        backgroundColor = appBgColor,
        topBar = {
            TopAppBar(
                backgroundColor = appTextBg,
                title = {
                    Text(text = "Artist", fontWeight = FontWeight.Bold, color = Color.White)
                }
            )
        },

        ) { innerPadding ->
        LaunchedEffect(Unit) {
            artViewModel.listAllArtist()
        }
        val screenState = artViewModel.allArtistScreenState.collectAsStateWithLifecycle().value


        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

            if (screenState.isLoading) {
                ProgressBar()
            } else {
                val list = screenState.success ?: emptyList()

                LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top) {
                    items(
                        items = list
                    ) { user ->
                        ArtistCard(user)
                    }
                }

            }
        }
    }




}

@Composable
fun ArtistCard(user: User) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            AsyncImage(
                model = user.profileImage, // local gallery Uri
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(50)) // clip to circle
                    .border(
                        width = 3.dp,                // stroke width
                        color = appColor,         // stroke color
                        shape = RoundedCornerShape(50) // must match clip shape
                    ),
                placeholder = painterResource(R.drawable.user)
            )


            user.name?.let { Text(text = it, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 20.sp) }
            // You can add profile image, description, etc.
        }
    }
}
