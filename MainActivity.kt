package com.example.contadordecafgasparianoalvarezismael

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppDeCafe()
        }
    }
}

@Composable
fun AppDeCafe() {
    var cantidadDeTazas by remember { mutableStateOf(0) }

    PantallaContador(
        tazasActuales = cantidadDeTazas,
        alPresionarAñadir = { cantidadDeTazas++ },
        alPresionarReiniciar = { cantidadDeTazas = 0 }
    )
}

@Composable
fun PantallaContador(
    tazasActuales: Int,
    alPresionarAñadir: () -> Unit,
    alPresionarReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Tazas de café: $tazasActuales",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Button(onClick = alPresionarAñadir) {
                Text("Añadir taza")
            }

            Button(onClick = alPresionarReiniciar) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        if (tazasActuales >= 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}