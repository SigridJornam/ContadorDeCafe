package com.example.contadordecafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llamamos a la pantalla principal
                    ContadorCafeScreen()
                }
            }
        }
    }
}

// 1. STATEFUL COMPOSABLE: Aquí "elevamos" el estado.
// Esta función guarda el número y la lógica, pero no dibuja los botones.
@Composable
fun ContadorCafeScreen() {
    // Creamos el estado que empieza en 0
    var tazas by remember { mutableStateOf(0) }

    // Llamamos a la UI y le pasamos el estado actual y las funciones para cambiarlo
    ContadorCafeUI(
        tazas = tazas,
        onAñadirTaza = { tazas++ }, // Incrementa en 1
        onReiniciar = { tazas = 0 } // Regresa a 0
    )
}

// 2. STATELESS COMPOSABLE: Aquí solo dibujamos la UI.
// Esta función no sabe cómo guardar datos, solo recibe instrucciones.
@Composable
fun ContadorCafeUI(
    tazas: Int,
    onAñadirTaza: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center, // Centra todo verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra horizontalmente
    ) {
        Text(
            text = "Tazas de café: $tazas",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp)) // Espacio en blanco

        Row {
            // Botón +1
            Button(onClick = onAñadirTaza) {
                Text("Añadir taza (+1)")
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Botón Reiniciar
            Button(onClick = onReiniciar) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // CONDICIONALES Y EL RETO DE LA RÚBRICA
        if (tazas >= 10) {
            Text(
                text = "¡Demasiada cafeína!",
                // Reto: Si es exactamente 10 es negro, si es mayor a 10 se vuelve ROJO
                color = if (tazas > 10) Color.Red else Color.Black,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewContadorCafe() {
    ContadorCafeScreen()
}