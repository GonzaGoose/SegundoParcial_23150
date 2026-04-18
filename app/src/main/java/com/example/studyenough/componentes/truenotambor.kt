package com.example.studyenough.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

import com.example.studyenough.R

@Composable
fun truenotamborView (navegante: NavHostController = rememberNavController()){
    Column() {
        Spacer(modifier = Modifier.height(50.dp))
        Image(painter = painterResource(id = R.drawable.trueno02),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(120.dp))
        Text("Trueno Tambor", fontSize = 18.sp, modifier = Modifier.offset(x = 200.dp))
        Row() {
            Text("Marejada")
            Image(painter = painterResource(id = R.drawable.marejeada),
                contentDescription = null,)
        }
        Text("Descripción: Este solitario dragón habita en cuevas y estanques marinos, si se le molesta puede producir un golpe de sonido que mata hombres a corta distancia")
        Text("Nivel de Peligro: En extremo peligroso,")
        Text("Entrenable: Sí")
        Row() {
            OutlinedButton(

                onClick = {
                    navegante.navigate(route = DragonList)
                }

            )
            {

                Text("Luchar")
            }
            OutlinedButton(

                onClick = {
                    navegante.navigate(route = DragonList)
                }

            )
            {

                Text("Entrenar")
            }
            OutlinedButton(

                onClick = {
                    navegante.navigate(route = DragonList)
                }

            )
            {

                Text("Huir")
            }
        }

    }
}