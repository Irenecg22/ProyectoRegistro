package com.example.proyectoregistro

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoregistro.ui.theme.ProyectoRegistroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Esta línea hace que la app se vea de borde a borde en la pantalla
        enableEdgeToEdge()

        // Llamamos al contenido de la app (usando Compose)
        super.onCreate(savedInstanceState)
        setContent {
            ProyectoRegistroTheme {
                // Scaffold = estructura básica para la pantalla (con márgenes seguros)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaInicio(
                        modifier = Modifier.padding(innerPadding),
                        onLoginClick = {
                            // Cuando pulsamos el botón, pasamos a la pantalla de login
                          //  val intent = Intent(this, LoginActivity::class.java)
                            startActivity(intent)
                        },
                        onRegisterClick = {
                            // Cuando pulsamos el texto, vamos al registro
                           val intent = Intent(this, Registro::class.java)
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}



@Composable
fun PantallaInicio(
    modifier: Modifier = Modifier,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit  //unit
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier.size(140.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))


        Text("Instagram", fontSize = 38.sp)

        Spacer(modifier = Modifier.height(40.dp))


        Button(onClick = onLoginClick) {
            Text("Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(15.dp))


        TextButton(onClick = onRegisterClick) {
            Text("¿No tienes cuenta? Haz click ")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaInicioPreview() {
    ProyectoRegistroTheme {
        PantallaInicio(onLoginClick = {}, onRegisterClick = {})
    }
}
