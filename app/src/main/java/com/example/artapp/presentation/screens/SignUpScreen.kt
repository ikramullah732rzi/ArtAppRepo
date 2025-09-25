package com.example.artapp.presentation.screens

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.artapp.R
import com.example.artapp.data.modles.User
import com.example.artapp.data.utils.USER_CREATED
import com.example.artapp.presentation.common.ProgressBar
import com.example.artapp.presentation.navigations.DestinationScreen
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appPlaceHolderColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun CreateUserScreenUI(
    navController: NavController,
    artViewModel: ArtViewModel = hiltViewModel()
) {
    var artWorkImage by remember {
        mutableStateOf("")
    }
    val mcontext = LocalContext.current
    var email by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var uri by remember {
        mutableStateOf<Uri?>(null)
    }
    val imagePickerLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()){pickedUri->
        uri = pickedUri
        val msg = pickedUri?.toString() ?: "No image selected"
        Toast.makeText(mcontext, msg, Toast.LENGTH_SHORT).show()
    }

    val context = LocalContext.current
    val state = artViewModel.createUserScreenState.collectAsStateWithLifecycle().value
    val imageState = artViewModel.uploadImageEventState.collectAsStateWithLifecycle().value

    LaunchedEffect(state.success) {
        if (state.success == USER_CREATED) {
            Toast.makeText(context, USER_CREATED, Toast.LENGTH_SHORT).show()
            navController.navigate(DestinationScreen.NestedScreen) {
                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    // Upload image when new Uri is selected
    LaunchedEffect(uri) {
        uri?.let { artViewModel.uploadImage(it) }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(appBgColor),
        contentAlignment = Alignment.Center
    ) {
        when {
            state.isLoading -> {
                ProgressBar()
            }

            state.error != null -> {
                Text(text = state.error, color = Color.Red)
                Log.d("debug", "CreateUserScreenUI: ${state.error}")
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Create Account",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 27.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    if (imageState.isLoading) {
                        ProgressBar()
                    } else {
                        when {
                            //  If upload success → show uploaded image from ImgBB (URL)
                            imageState.success != null -> {
                                Log.d("debug", "image Url come from server in sign up screen   : ${imageState.success}")
                                artWorkImage = imageState.success
                                AsyncImage(
                                    model = imageState.success,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(180.dp)
                                        .background(
                                            color = Color.Transparent,
                                            shape = RoundedCornerShape(50.dp),
                                        )
                                )

                            }

                            //  If user has selected an image but upload not completed yet
                            uri != null -> {
                                Log.d("debug", "condition 2 : in sign up screen ${imageState.error}")

                                AsyncImage(
                                    model = uri, // local gallery Uri
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(180.dp)
                                        .background(
                                            color = Color.Transparent,
                                            shape = RoundedCornerShape(50.dp),
                                        )
                                )
                            }

                            //  If nothing selected yet → show placeholder
                            else -> {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Log.d("debug", "condition 3 : in sign up screen ${imageState.error}")

                                    Image(
                                        painter = painterResource(R.drawable.user),
                                        contentDescription = null,
                                        modifier = Modifier.clickable {
                                            imagePickerLauncher.launch("image/*")
                                        }
                                    )
                                    androidx.compose.material.Text(
                                        text = "Tap to Upload Image",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(appTextBg, shape = RoundedCornerShape(12.dp)),
                        placeholder = { Text(text = "Name", color = appPlaceHolderColor) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(appTextBg, shape = RoundedCornerShape(12.dp)),
                        placeholder = { Text(text = "Email", color = appPlaceHolderColor) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(appTextBg, shape = RoundedCornerShape(12.dp)),
                        placeholder = { Text(text = "Password", color = appPlaceHolderColor) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(appTextBg, shape = RoundedCornerShape(12.dp)),
                        placeholder = { Text(text = "Confirm Password", color = appPlaceHolderColor) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            when {
                                name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || artWorkImage.isEmpty() -> {
                                    Toast.makeText(context, "All Fields Needed", Toast.LENGTH_SHORT).show()
                                }

                                password != confirmPassword -> {
                                    Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
                                }

                                else -> {
                                    artViewModel.createUser(
                                        User(
                                            profileImage = artWorkImage,
                                            name = name,
                                            email = email,
                                            password = password
                                        )
                                    )
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(appColor)
                    ) {
                        Text(text = "Sign Up", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Already have an Account? Login",
                        color = appColor,
                        modifier = Modifier.clickable {
                            navController.navigate(DestinationScreen.LoginScreen)
                        }
                    )
                }
            }
        }
    }
}
