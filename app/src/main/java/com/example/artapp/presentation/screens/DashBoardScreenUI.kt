package com.example.artapp.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomAppBar
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEachIndexed
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.artapp.presentation.common.ArtistScreenUi
import com.example.artapp.presentation.common.FavouriteScreenUi
import com.example.artapp.presentation.common.HomeScreenUi
import com.example.artapp.presentation.common.PostScreenUi
import com.example.artapp.presentation.common.ProfileScreenUi
import com.example.artapp.ui.theme.appColor
import com.example.artapp.ui.theme.appTextBg
import com.example.artapp.R
import com.example.artapp.presentation.viewmodels.ArtViewModel


@Composable
fun DashBoardScreenUI(navController: NavController,artViewModel: ArtViewModel= hiltViewModel()) {
    val bottomList = listOf(
        BottomItem(
            title = "Home",
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home
        ),
        BottomItem(
            title = "Artists",
            selectedIcon = ImageVector.vectorResource(R.drawable.ic_selected_community),
            unselectedIcon = ImageVector.vectorResource(R.drawable.ic_unselected)
        ),
        BottomItem(
            title = "",
            selectedIcon = Icons.Filled.Add,
            unselectedIcon = Icons.Outlined.Add
        ),
        BottomItem(
            title = "Fav",
            selectedIcon = Icons.Filled.Favorite,
            unselectedIcon = Icons.Outlined.FavoriteBorder
        ), BottomItem(
            title = "Profile",
            selectedIcon = Icons.Filled.Person,
            unselectedIcon = Icons.Outlined.Person
        )

    )
    val selectedIndex = rememberSaveable {
        mutableIntStateOf(4)
    }
    Scaffold(

        bottomBar = {
            BottomAppBar(
                backgroundColor = appTextBg
            ){
                bottomList.fastForEachIndexed { index, item ->
                    val color = if(index==selectedIndex.intValue){
                        appColor
                    }else{
                        Color.White
                    }
                    BottomNavigationItem(
                        onClick = {
                            selectedIndex.intValue = index
                        },
                        label = {
                            Text(item.title, color = color)
                        },
                        selected = selectedIndex.intValue == index,
                        icon = {
                            if (index == 2) {
                                Icon(
                                    imageVector = if (selectedIndex.intValue == index) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = null,
                                    tint = appColor,
                                    modifier = Modifier
                                        .size(45.dp)
                                        .align(Alignment.CenterVertically)
                                        .background(color = appColor, RoundedCornerShape(50))
                                        .padding(12.dp)
                                        .background(color = Color.White, RoundedCornerShape(50))
                                )
                            } else {
                                Icon(
                                    imageVector = if (selectedIndex.intValue == index) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = null,
                                    tint = color,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    )
                }
            }
        }
    ) { innerpadding ->

        when (selectedIndex.intValue) {
            0 -> {
                HomeScreenUi(artViewModel)
            }

            1 -> {
                ArtistScreenUi(artViewModel)
            }

            2 -> {
                PostScreenUi(artViewModel,selectedIndex.intValue){
                    selectedIndex.intValue=0
                }
            }

            3 -> {
                FavouriteScreenUi(artViewModel)
            }

            4 -> {
                ProfileScreenUi(artViewModel,navController,selectedIndex.intValue)
            }
        }
    }
}


data class BottomItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)