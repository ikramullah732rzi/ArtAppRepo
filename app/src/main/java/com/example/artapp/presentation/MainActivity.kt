package com.example.artapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.artapp.presentation.navigations.App
import com.example.artapp.presentation.navigations.DestinationScreen
import com.example.artapp.presentation.navigations.SecondDestinationScreen
import com.example.artapp.ui.theme.ArtAppTheme
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var firebaseAuth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        val startScreen = if(firebaseAuth.currentUser!=null){
                            DestinationScreen.NestedScreen
                        }else{
                            DestinationScreen.LoginScreen
                        }
                        App(startScreen)
                    }
                }
            }
        }
    }
}

