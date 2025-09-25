package com.example.artapp.presentation.navigations

//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.artapp.presentation.screens.CreateUserScreenUI
import com.example.artapp.presentation.screens.DashBoardScreenUI
import com.example.artapp.presentation.screens.LoginScreenUI
import kotlinx.serialization.Serializable

@Composable
fun App(startScreen: Any) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = startScreen) {
        composable<DestinationScreen.SignUpScreen> {
            CreateUserScreenUI(navController)
        }
        composable<DestinationScreen.LoginScreen> {
            LoginScreenUI(navController)
        }
        navigation<DestinationScreen.NestedScreen>(startDestination = SecondDestinationScreen.DashBoardScreen) {
            composable<SecondDestinationScreen.DashBoardScreen> {
                DashBoardScreenUI(navController)
            }
           /* composable<SecondDestinationScreen.Artist> {
                Text("Artist")
            }
            composable<SecondDestinationScreen.Post> {
                Text("Post")
            }
            composable<SecondDestinationScreen.Favourite> {
                Text("Favourite")
            }
            composable<SecondDestinationScreen.Profile> {
                Text("Profile")
            }*/
        }
    }
}


@Serializable
sealed class DestinationScreen {
    @Serializable data object SignUpScreen : DestinationScreen()
    @Serializable data object LoginScreen : DestinationScreen()
    @Serializable data object NestedScreen : DestinationScreen()
}

@Serializable
sealed class SecondDestinationScreen {
    @Serializable
    data object Home : SecondDestinationScreen()

    @Serializable
    data object DashBoardScreen : SecondDestinationScreen()

    @Serializable
    data object Artist : SecondDestinationScreen()

    @Serializable
    data object Post : SecondDestinationScreen()

    @Serializable
    data object Favourite : SecondDestinationScreen()

    @Serializable
    data object Profile : SecondDestinationScreen()
}