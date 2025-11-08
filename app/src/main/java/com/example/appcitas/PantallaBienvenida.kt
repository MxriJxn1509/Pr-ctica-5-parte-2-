package com.example.appcitas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun WelcomeScreen() {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "Fondo de pantalla",
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.90f),
            contentScale = ContentScale.Crop
        )

        // Usar scrool para que desplazee la pantalla sin que los botones se muevan
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(58.dp))


            Image(
                painter = painterResource(id = R.drawable.icono_logo),
                contentDescription = "Logo MABERID",
                modifier = Modifier.size(295.dp)
            )

            Spacer(modifier = Modifier.height(25.dp))


            Text(
                text = "MABERID",
                color = Color.Black,
                fontSize = 40.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(15.dp))


            Text(
                text = "Tu salud, nuestra prioridad.💙",
                color = Color(0xFF5E5656),
                fontSize = 20.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.alpha(0.8f)
            )

            Spacer(modifier = Modifier.height(85.dp))


            Button(
                onClick = { /* TODO: Acción de Iniciar Sesión */ },
                shape = RoundedCornerShape(40.dp),
                modifier = Modifier
                    .fillMaxWidth(0.85f) //.85PARA AJUSTAR AL ANCHO DE PANTALLA
                    .height(58.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2DA6FC).copy(alpha = 0.8f)
                )
            ) {
                Text(
                    text = "Iniciar sesión",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(60.dp))


            Button(
                onClick = { /* TODO: Acción de Crear Cuenta */ },
                shape = RoundedCornerShape(40.dp),
                modifier = Modifier
                    .fillMaxWidth(0.85f)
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

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen()
}
