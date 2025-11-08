package com.example.appcitas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nombrecompleto by remember { mutableStateOf("") }
    var confirmarcontrasena by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "Fondo de pantalla",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Contenido principal scrollable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(88.dp))


            Text(
                text = "Crea tu cuenta",
                color = Color(0xFF317E48),
                fontSize = 40.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(60.dp))

            TextField(
                value = nombrecompleto,
                onValueChange = { email = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Nombre completo",
                        color = Color(0xFF5E5656),
                        fontSize = 18.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                },
                shape = RoundedCornerShape(10.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(60.dp))


            TextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Correo electrónico",
                        color = Color(0xFF5E5656),
                        fontSize = 18.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                },
                shape = RoundedCornerShape(10.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(60.dp))


            TextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Contraseña",
                        color = Color(0xFF5E5656),
                        fontSize = 18.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                },
                shape = RoundedCornerShape(10.dp),
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )


            Spacer(modifier = Modifier.height(60.dp))

            TextField(
                value = confirmarcontrasena,
                onValueChange = { password = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Confirmar contraseña",
                        color = Color(0xFF5E5656),
                        fontSize = 18.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                },
                shape = RoundedCornerShape(10.dp),
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(90.dp))


            Button(
                onClick = { /* adfghjk */ },
                shape = RoundedCornerShape(40.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF25C1C1).copy(alpha = 0.8f)
                )
            ) {
                Text(
                    text = "Crear cuenta",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Footer
            Row {
                Text(
                    text = "¿Ya tienes una cuenta? ",
                    color = Color(0xFF5E5656),
                    fontSize = 16.sp,
                    fontFamily = FontFamily.SansSerif
                )
                Text(
                    text = "Inicia sesión",
                    color = Color(0xFF2DA6FC),
                    fontSize = 16.sp,
                    fontFamily = FontFamily.SansSerif
                )
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    RegisterScreen()
}
