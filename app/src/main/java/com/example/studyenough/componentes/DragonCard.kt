package com.example.studyenough.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.studyenough.R

@Composable
fun DragonCard(
    nombre: String,
               imagenResId: Int,
    navegante: NavHostController,
    destino : Any
               ){
    Card() {
        Column(Modifier.width(400.dp)) {

        Image(painter = painterResource(id = imagenResId),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(250.dp).clickable {
                navegante.navigate(route = destino)
            })

            Column(Modifier.background(color = Color.Black).fillMaxWidth())
            {
                Text(nombre, modifier = Modifier.offset(x = 150.dp), color = Color.White)
            }


    }}

}