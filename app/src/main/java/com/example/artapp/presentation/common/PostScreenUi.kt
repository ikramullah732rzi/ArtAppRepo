package com.example.artapp.presentation.common

import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.artapp.R
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.data.utils.POST_ADDED
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appPlaceHolderColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun PostScreenUi(artViewModel: ArtViewModel, intValue: Int, selectedIndex: (Int) -> Unit) {
    val context = LocalContext.current

    // State variables
    var artWorkTitle by remember { mutableStateOf("") }
    var artWorkDescription by remember { mutableStateOf("") }
    var postArtWork by remember {
        mutableStateOf(PostArtWork())
    }
    var artWorkImage by remember {
        mutableStateOf("")
    }
    var uri by remember { mutableStateOf<Uri?>(null) }

    // Observe upload state from ViewModel
    val imageState = artViewModel.uploadImageEventState.collectAsStateWithLifecycle().value
    val postState = artViewModel.uploadPostEventState.collectAsStateWithLifecycle().value
    // Image picker launcher
    val imagePickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { pickedUri ->
            uri = pickedUri
            val msg = pickedUri?.toString() ?: "No image selected"
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }

    // Upload image when new Uri is selected
    LaunchedEffect(uri) {
        uri?.let { artViewModel.uploadImage(it) }
    }



    Scaffold(
        topBar = {
            TopAppBar(
                backgroundColor = appTextBg,
                title = {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Add ArtWork",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },
                navigationIcon = {
                    Text(
                        text = "Back",
                        fontWeight = FontWeight.Bold,
                        color = appColor
                    )
                },
                actions = {
                    Text(
                        text = "Save",
                        fontWeight = FontWeight.Bold,
                        color = appColor
                    )
                }
            )
        },
        modifier = Modifier.fillMaxSize(),
        backgroundColor = appBgColor,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (postState.isLoading) {
                ProgressBar()
            } else if (postState.success == POST_ADDED) {
                selectedIndex.invoke(0)
                Log.w("debug", "----------/////////////-----------: ${postState.success}")
                    artViewModel.resetPostState()
            } else {
                // Image upload section
                if (imageState.isLoading) {
                    ProgressBar()
                } else {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        backgroundColor = appTextBg
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (imageState.isLoading) {
                                CircularProgressIndicator()
                            } else {
                                when {
                                    //  If upload success → show uploaded image from ImgBB (URL)
                                    imageState.success != null -> {
                                        Log.d("debug", "image Url come from server  : ${imageState.success}")
                                        artWorkImage = imageState.success
                                        AsyncImage(
                                            model = imageState.success,
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop
                                        )

                                    }

                                    //  If user has selected an image but upload not completed yet
                                    uri != null -> {
                                        Log.d("debug", "condition 2: ${imageState.error}")

                                        AsyncImage(
                                            model = uri, // local gallery Uri
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop
                                        )
                                    }

                                    //  If nothing selected yet → show placeholder
                                    else -> {
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Log.d("debug", "condition 3: ${imageState.error}")

                                            Image(
                                                painter = painterResource(R.drawable.upload),
                                                contentDescription = null,
                                                colorFilter = ColorFilter.tint(Color.White),
                                                modifier = Modifier.clickable {
                                                    imagePickerLauncher.launch("image/*")
                                                }
                                            )
                                            Text(
                                                text = "Tap to Upload Image",
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Title input
                OutlinedTextField(
                    value = artWorkTitle,
                    onValueChange = { artWorkTitle = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(appTextBg, shape = RoundedCornerShape(12.dp)),
                    placeholder = {
                        Text("ArtWork Title", color = appPlaceHolderColor)
                    }
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Description input
                OutlinedTextField(
                    value = artWorkDescription,
                    onValueChange = { artWorkDescription = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(appTextBg, shape = RoundedCornerShape(12.dp)),
                    placeholder = {
                        Text("Write a Short Description...", color = appPlaceHolderColor)
                    },
                    minLines = 10
                )

                Spacer(modifier = Modifier.height(10.dp))

                // ----------------------------------
                Button(
                    onClick = {
                        artWorkImage.let { it ->
                            postArtWork.title = artWorkTitle
                            postArtWork.description = artWorkDescription
                            postArtWork.artImage = it
                            artViewModel.postArtWork(postArtWork) // call directly
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 30.dp),
                    colors = ButtonDefaults.buttonColors(appColor)
                ) {
                    Text("Save ArtWork 🎨", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}



