package com.example.studyenough.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Preview(showBackground = true)
@Composable
fun Previewer(){
    val prueba= Model(nombre = "Gonzalo", carrera = "Muerto")
    Ded(prueba){

    }
}

@Composable

fun Ded(obj: Model, selected:()->Unit){
    Card(modifier = Modifier.fillMaxWidth().padding(10.dp), colors = CardDefaults.cardColors(containerColor = Color.Gray)){
        Column(modifier = Modifier.fillMaxWidth()){
            Text(text = obj.nombre)
        }

    }

}