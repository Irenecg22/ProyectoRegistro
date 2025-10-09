package com.example.proyectoregistro

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyectoregistro.ui.theme.ProyectoRegistroTheme


class Login : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProyectoRegistroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaLogin(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PantallaLogin(modifier: Modifier = Modifier) {
    val context = LocalContext.current


    var nickname by remember {
        mutableStateOf("") }
    var password by remember {
        mutableStateOf("") }


    val prefs = context.getSharedPreferences("userData", Context.MODE_PRIVATE)


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = nickname,
            onValueChange = { nickname = it },
            label = { Text("Nickname") }
        )

        Spacer(modifier = Modifier.height(10.dp))


        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") }
        )

        Spacer(modifier = Modifier.height(20.dp))


        Button(onClick = {

            val savedNickname = prefs.getString("nickname", null)
            val savedPassword = prefs.getString("password", null)


            if (nickname == savedNickname && password == savedPassword) {
                Toast.makeText(context, "Inicio de sesión correcto", Toast.LENGTH_SHORT).show()


               
                val intent = Intent(context, DatosUsuario::class.java)
                context.startActivity(intent)
            } else {
                Toast.makeText(context, "Datos incorrectos", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Iniciar sesión")
        }

        Spacer(modifier = Modifier.height(10.dp))


        Button(onClick = {
            val intent = Intent(context, Registro::class.java)
            context.startActivity(intent)
        }) {
            Text("Registrarse")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaLoginPreview() {
    ProyectoRegistroTheme {
        PantallaLogin()
    }
}
