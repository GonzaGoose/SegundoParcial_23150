package com.example.studyenough.componentes


import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable



@Serializable
object ListView

@Serializable
object DragonList

@Serializable
object Truenotambor




@Preview(showBackground = true)
@Composable
fun NavManager(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ListView
    ){
        composable<ListView> {
            InicioView(navegante = navController)
        }

        composable<DragonList> {
            DragonListView(navegante = navController)
        }

        composable<Truenotambor> {
            truenotamborView(navegante = navController)
        }


    }
}

