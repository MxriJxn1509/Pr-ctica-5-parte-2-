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
fun AgendarScreen() {
    var nombrecompleto by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var servicio by remember { mutableStateOf("") }
    var fechahora by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "Fondo de pantalla",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        //  scrollable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(88.dp))


            Text(
                text = "Agendar cita",
                color = Color(0xFF00489A),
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
                onValueChange = { nombrecompleto = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Nombre del paciente",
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
                value = edad,
                onValueChange = { edad = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Edad",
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
                value = servicio,
                onValueChange = { servicio = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Servicio / Especialidad",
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
                value = fechahora,
                onValueChange = { fechahora = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .alpha(0.8f),
                placeholder = {
                    Text(
                        text = "Fecha y hora",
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
                    text = "Agendar cita",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

        }
    }
}

@Preview(showBackground = true)
@Composable
fun AgendarScreenPreview() {
    AgendarScreen()
}
