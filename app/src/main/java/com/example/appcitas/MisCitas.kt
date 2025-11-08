package com.example.appcitas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MisCitasScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {


        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "Fondo de pantalla",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Text(
                text = "Mis citas",
                color = Color(0xFF317E48),
                fontSize = 40.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(60.dp))


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(20.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = "Paciente: Mariana Peralta",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "Servicio: Consulta general",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Fecha: 05/10/2025",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Hora: 10:30 AM",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(60.dp))


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(20.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = "Paciente: Mariana Peralta",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "Servicio: Pediatría",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Fecha: 07/10/2025",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Hora: 4:00 PM",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(60.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(20.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = "Paciente: Mariana Peralta",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "Servicio: Cardiología",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Fecha: 07/10/2025",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Hora: 4:00 PM",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                }
            }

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
                    text = "Cerrar sesión",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MisCitasScreenPreview() {
    MisCitasScreen()
}

