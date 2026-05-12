package com.example.contadordecafgasparianoalvarezismael

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contadordecafgasparianoalvarezismael.ui.theme.ContadorDeCafGasparianoAlvarezIsmaelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aplicamos el tema personalizado del proyecto
            ContadorDeCafGasparianoAlvarezIsmaelTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppDeCafe()
                }
            }
        }
    }
}

@Composable
fun AppDeCafe() {
    var cantidadDeTazas by remember { mutableStateOf(0) }

    PantallaContador(
        tazasActuales = cantidadDeTazas,
        alPresionarAnadir = { cantidadDeTazas++ },
        alPresionarReiniciar = { cantidadDeTazas = 0 }
    )
}

@Composable
fun PantallaContador(
    tazasActuales: Int,
    alPresionarAnadir: () -> Unit,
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
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            Button(onClick = alPresionarAnadir) {
                Text("Añadir taza")
            }
            OutlinedButton(onClick = alPresionarReiniciar) {
                Text("Reiniciar")
            }
        }

        if (tazasActuales >= 10) {
            Spacer(modifier = Modifier.height(25.dp))
            Text(
                text = "¡Demasiada cafeína!",
                color = MaterialTheme.colorScheme.error, // Usamos el color de error del tema
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
