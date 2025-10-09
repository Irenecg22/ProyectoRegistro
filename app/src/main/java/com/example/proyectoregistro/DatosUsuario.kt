package com.example.proyectoregistro

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoregistro.ui.theme.ProyectoRegistroTheme

class DatosUsuario : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProyectoRegistroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaDatosUsuario(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PantallaDatosUsuario(modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val prefs = context.getSharedPreferences("userData", Context.MODE_PRIVATE)


    val nickname = prefs.getString("nickname", "")
    val email = prefs.getString("email", "")
    val password = prefs.getString("password", "")


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Nickname: $nickname", fontSize = 18.sp)
        Spacer(
            modifier = Modifier.height(12.dp))
        Text(
            text = "Email: $email", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Contraseña: $password", fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaDatosUsuarioPreview() {
    ProyectoRegistroTheme {
        PantallaDatosUsuario()
    }
}


