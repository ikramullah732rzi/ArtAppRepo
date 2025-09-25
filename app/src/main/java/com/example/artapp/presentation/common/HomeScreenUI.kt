package com.example.artapp.presentation.common

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun HomeScreenUi(artViewModel: ArtViewModel) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        backgroundColor = appBgColor,
        topBar = {
            TopAppBar(
                backgroundColor = appTextBg,
                title = {
                    Text(text = "Art Gallery", fontWeight = FontWeight.Bold, color = Color.White)
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LaunchedEffect(Unit) {
                artViewModel.listAllPost()
            }

            val screenState =
                artViewModel.listAllPostScreenState.collectAsStateWithLifecycle().value

            if (screenState.isLoading) {
                ProgressBar()
            } else {
                screenState.success.forEach { it ->
                    Log.d("debug", "HomeScreenUi______________________: $it")
                }

                LazyVerticalGrid(GridCells.Fixed(2), modifier = Modifier.fillMaxSize()) {
                    items(screenState.success) { postartwork ->
                        SampleHome(postartwork)
                    }
                }
            }
        }
    }
}

@Composable
private fun SampleHome(postartwork: PostArtWork) {
    Card(modifier = Modifier
        .fillMaxSize()
        .padding(3.dp), backgroundColor = appTextBg)
    {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clickable {
                    // adding to favourite
                }
        ) {
            AsyncImage(
                model = postartwork.artImage,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(190.dp)
                    .padding(bottom = 5.dp)

            )
            Text(
                text = postartwork.title.toString(),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 5.dp)

            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly){
                Text(
                    text = postartwork.description.toString(),
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 5.dp)
                )
         /*       Icon(imageVector = Icons.Outlined.FavoriteBorder,
                    "Favourite Artist",
                    modifier = Modifier.background(color = appColor, shape = RoundedCornerShape(20.dp)))*/
            }
        }
    }
}
