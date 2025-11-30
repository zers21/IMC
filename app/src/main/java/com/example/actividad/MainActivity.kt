package com.example.actividad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat.enableEdgeToEdge
import com.example.actividad.ui.components.cardParaAltura
import com.example.actividad.ui.components.cardParaPeso
import com.example.actividad.ui.theme.ActividadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActividadTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}


@Composable
fun IMCComposable(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxSize().weight(weight = 1f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            cardParaPeso()
            cardParaAltura()
        }
        Box(Modifier.fillMaxSize().weight(weight = 1f), contentAlignment = Alignment.Center) {
            Text(text = "Calcular")
        }

        Box(Modifier.fillMaxSize().weight(weight = 1f), contentAlignment = Alignment.Center) {
            Text(text = "Limpiar")

        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview(){
    IMCComposable()
}

@Composable
fun IMC(modifier: Modifier = Modifier){
    var peso by remember { mutableStateOf(value = 80) }
    var altura by remember { mutableStateOf(value = 180) }
    var imc by remember { mutableStateOf(value = 0.0) }

    val onIncrementPeso: () -> Unit { peso++}

}