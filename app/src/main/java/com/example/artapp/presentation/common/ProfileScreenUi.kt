package com.example.artapp.presentation.common

import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.artapp.R
import com.example.artapp.presentation.navigations.DestinationScreen
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun ProfileScreenUi(artViewModel: ArtViewModel, navController: NavController, intValue: Int) {
    val context = LocalContext.current
    val description = "I am an Android developer with a strong focus on building modern, efficient, and user-friendly mobile applications. Experienced in Kotlin, Jetpack Compose, MVVM, and Firebase, I enjoy turning ideas into functional products with clean architecture and smooth performance. I’m passionate about learning new technologies, solving problems, and creating apps that deliver real value to users."
    var expanded by remember { mutableStateOf(false) }
    val state = artViewModel.profileScreenState.collectAsStateWithLifecycle().value
    val refresh = if (intValue == 4) {
        true
    } else {
        false
    }
    LaunchedEffect(refresh) {
        artViewModel.profileDetails()
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        backgroundColor = appBgColor,
        topBar = {
            TopAppBar(
                backgroundColor = appTextBg,
                title = {
                    Text(text = "Profile", fontWeight = FontWeight.Bold, color = Color.White)
                },
                actions = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More options", tint = Color.White)
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {

                        DropdownMenuItem(onClick = {
                            artViewModel.singOutUser()
                            Toast.makeText(context, "Log Out Successful", Toast.LENGTH_SHORT).show()
                            navController.navigate(DestinationScreen.LoginScreen) {
                                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                                launchSingleTop = true
                            }
                            expanded = false
                        }
                            ) {
                            Text("Logout")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            if (state.isLoading) {
                ProgressBar()
            } else if (state.success != null) {
                Column(modifier = Modifier.fillMaxSize() , horizontalAlignment = Alignment.CenterHorizontally){
                    Spacer(modifier = Modifier.height(10.dp))
                    AsyncImage(
                        model = state.success.profileImage, // local gallery Uri
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(150.dp)
                            .clip(RoundedCornerShape(50)) // clip to circle
                            .border(
                                width = 3.dp,                // stroke width
                                color = appColor,         // stroke color
                                shape = RoundedCornerShape(50) // must match clip shape
                            ),
                        placeholder = painterResource(R.drawable.user)
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    androidx.compose.material3.Text(
                        text = "${state.success.name}",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 27.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    androidx.compose.material3.Text(
                        text =description,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                }
            }
        }
    }
}

