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
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyectoregistro.ui.theme.ProyectoRegistroTheme
import java.util.regex.Pattern

class Registro : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProyectoRegistroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaRegistro(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}




@Composable
fun PantallaRegistro(modifier: Modifier = Modifier) {



        var text by remember { mutableStateOf(TextFieldValue("")) }


    val context = LocalContext.current
    var nickname by remember {
        mutableStateOf("") }
    var email by remember {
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

        OutlinedTextField(
            value = nickname,
            onValueChange = { nickname = it },
            label = { Text("Nickname") }
        )

        Spacer(modifier = Modifier.height(10.dp))


        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        Spacer(modifier = Modifier.height(10.dp))


        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") }
        )

        Spacer(modifier = Modifier.height(20.dp))


        Button(onClick = {

            val nicknameGuardado= prefs.getString("nickname", null)
            val emailGuardado = prefs.getString("email", null)


            when {
                nickname.length < 3 ->
                    Toast.makeText(context, "El nickname debe tener al menos 3 caracteres", Toast.LENGTH_SHORT).show()

                nicknameGuardado == nickname ->
                    Toast.makeText(context, "Ese nickname ya está registrado", Toast.LENGTH_SHORT).show()

                !Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email) ->  //estructura email
                    Toast.makeText(context, "Email inválido", Toast.LENGTH_SHORT).show()

                emailGuardado == email ->
                    Toast.makeText(context, "Ese email ya está registrado", Toast.LENGTH_SHORT).show()

                password.length < 8 || !password.any { it.isDigit() } || !password.any { it.isLetter() } ->
                    Toast.makeText(context, "La contraseña debe tener 8 caracteres, letras y números", Toast.LENGTH_SHORT).show()

                else -> {

                    prefs.edit().apply {
                        putString("nickname", nickname)
                        putString("email", email)
                        putString("password", password)
                        apply()
                    }

                    Toast.makeText(context, "Registro correcto", Toast.LENGTH_SHORT).show()


                    val intent = Intent(context, Login::class.java)
                    context.startActivity(intent)
                }
            }
        }) {
            Text("Registrar")
        }

        Spacer(modifier = Modifier.height(10.dp))


        Button(onClick = {
            val intent = Intent(context, Login::class.java)
            context.startActivity(intent)
        }) {
            Text("Volver inicio de sesión")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun PantallaRegistroPreview() {
    ProyectoRegistroTheme {
        PantallaRegistro()
    }
}
