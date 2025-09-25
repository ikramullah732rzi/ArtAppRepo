package com.example.artapp.presentation.screens

import android.util.Log
import android.widget.Toast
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldColors
import androidx.compose.material.TextFieldDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.artapp.data.modles.User
import com.example.artapp.data.utils.LOGIN_SUCCESSFUL
import com.example.artapp.data.utils.USER_CREATED
import com.example.artapp.presentation.common.ProgressBar
import com.example.artapp.presentation.navigations.DestinationScreen
import com.example.artapp.presentation.viewmodels.ArtViewModel
import com.example.artapp.ui.theme.appBgColor
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appPlaceHolderColor
import com.example.artapp.ui.theme.appTextBg

@Composable
fun LoginScreenUI(
    navController: NavController,
    artViewModel: ArtViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    val state = artViewModel.loginUserScreenState.collectAsStateWithLifecycle().value

    LaunchedEffect(state.success) {
        if (state.success == LOGIN_SUCCESSFUL) {
            Toast.makeText(context, LOGIN_SUCCESSFUL, Toast.LENGTH_SHORT).show()
            navController.navigate(DestinationScreen.NestedScreen) {
                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                launchSingleTop = true
            }
        }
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
                Log.d("debug", "LoginScreenUI: ${state.error}")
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
                        text = "Welcome Back 👏",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 27.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(text = "Sign in to continue", color = appTextBg)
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

                    Text(text = "Forgot Password?", color = appColor)
                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            when {
                                email.isEmpty() || password.isEmpty() -> {
                                    Toast.makeText(context, "All Fields Needed", Toast.LENGTH_SHORT).show()
                                }
                                else -> {
                                    artViewModel.loginUser(
                                        User(email = email, password = password)
                                    )
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(appColor)
                    ) {
                        Text(text = "Login", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Don't have an Account? Sign Up",
                        color = appColor,
                        modifier = Modifier.clickable {
                            navController.navigate(DestinationScreen.SignUpScreen)
                        }
                    )
                }
            }
        }
    }
}
