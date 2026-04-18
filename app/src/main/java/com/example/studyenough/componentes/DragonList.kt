package com.example.studyenough.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.studyenough.R

@Composable
fun DragonListView(navegante: NavHostController = rememberNavController()){

    Column() {
        Spacer(modifier = Modifier.size(50.dp))
        Row() {
            Text("Elije un Dragón", fontSize = 36.sp )
            OutlinedButton(

                onClick = {
                    navegante.navigate(route = ListView)
                }

            )
            {

                Text("Cerrar libro")
            }
        }
        LazyColumn(Modifier.padding(all = 8.dp)) {
            item(){
                DragonCard(nombre = "Trueno Tambot", imagenResId = R.drawable.trueno01,navegante = navegante, destino = Truenotambor)
                Spacer(modifier = Modifier.height(8.dp))
                DragonCard(nombre = "Cortaleña", imagenResId = R.drawable.cortalena01,navegante = navegante, destino = Truenotambor)
                Spacer(modifier = Modifier.height(8.dp))
                DragonCard(nombre = "Caldero", imagenResId = R.drawable.caldero01,navegante = navegante, destino = Truenotambor)
                Spacer(modifier = Modifier.height(8.dp))
                DragonCard(nombre = "Metamorfola", imagenResId = R.drawable.metamorfala01,navegante = navegante, destino = Truenotambor)
                Spacer(modifier = Modifier.height(8.dp))
                DragonCard(nombre = "Muerte susurrante", imagenResId = R.drawable.trueno01,navegante = navegante, destino = Truenotambor)
                Spacer(modifier = Modifier.height(8.dp))
                DragonCard(nombre = "Furia Nocturna", imagenResId = R.drawable.cortalena01,navegante = navegante, destino = Truenotambor)
                Spacer(modifier = Modifier.height(8.dp))

            }

        }
    }

}