package com.fic.composefornicador

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.fic.composefornicador.ui.theme.ComposeFornicadorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFornicadorTheme {
                ContenedorPreview()
            }
        }
    }
}





@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContenedorPreview() {
    ComposeFornicadorTheme(darkTheme = false) {
        // Mantenemos el Box para cuando quieras poner la imagen de fondo
        Box(modifier = Modifier.fillMaxSize()) {
            // Aquí iría tu Image(...) de fondo (asegúrate de que esté antes del Scaffold)
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = androidx.compose.ui.graphics.Color.Transparent
            ) { innerPadding ->
                // MODIFICAMOS ESTA COLUMNA:
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize(), // Importante: que la columna ocupe toda la pantalla
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center, // Centra verticalmente (baja los textos)
                    horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally // Centra horizontalmente
                ) {
                    Text1()
                    Text2()
                    Text3()
                    Text4()
                    InputText()
                    Boton()
                }
            }
        }
    }
}
@Composable
fun Text1(){
    Text(text = "Hola Mundo\n")
}
@Composable
fun Text2(){
    Text(text = "Hola Mi amor Becky G\n")
}
@Composable
fun Text3(){
    Text(text = "Soy el Satoru Gojo\n")
}
@Composable
fun Text4(){
    Text(text = "¿Como me doy de baja, sin perder el semestre?\n")
}
@Composable
fun InputText() {
    var text by remember { mutableStateOf("") }
    Column {
        TextField(
            value = text,
            onValueChange = { newText ->
                text = newText
            },
            label = { Text("Escribe aquí") }
        )
        Text(text = "Escribiste: $text")
    }
}
@Composable
fun Boton(){
    var contador by remember { mutableStateOf(0) }
    Button(
        onClick = { contador++ },
        modifier = Modifier.padding()
    ) {
        Text(text = "Has hecho clic $contador veces")
    }
}
