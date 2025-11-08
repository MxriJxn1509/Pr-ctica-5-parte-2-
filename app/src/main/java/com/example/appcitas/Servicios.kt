package com.example.appcitas

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ServicesScreen() {

    Box(modifier = Modifier.fillMaxSize()) {

        // Fondo de pantalla
        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "Fondo de pantalla",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()) // scroll si hay muchas tarjetas
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            // --- Título "Servicios/" ---
            Text(
                text = "Servicios/",
                color = Color(0xFF00489A),
                fontSize = 35.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp)) // separacion para especialidades

            // --- Título "Especialidades" ---
            Text(
                text = "Especialidades",
                color = Color(0xFF317E48),
                fontSize = 35.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(50.dp))


            MenuCardWithImage(
                text = "Consulta médica general",
                imageResId = R.drawable.icono_consultagen,
                onClick = { /* jnnwmo */ }
            )
            Spacer(modifier = Modifier.height(35.dp))

            MenuCardWithImage(
                text = "Pediatría",
                imageResId = R.drawable.icono_pediatria,
                onClick = { /* aknjnc */ }
            )
            Spacer(modifier = Modifier.height(35.dp))

            MenuCardWithImage(
                text = "Ginecología",
                imageResId = R.drawable.icono_ginecologia,
                onClick = { /* ijjdi */ }
            )
            Spacer(modifier = Modifier.height(35.dp))

            MenuCardWithImage(
                text = "Cardiología",
                imageResId = R.drawable.icono_cardio,
                onClick = { /* dnknjken */ }
            )
            Spacer(modifier = Modifier.height(50.dp))


            Button(
                onClick = { /* jghaxgh */ },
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

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
private fun MenuCardWithImage(
    text: String,
    imageResId: Int,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth(0.85f)
            .height(100.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFCFDBE4),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = imageResId),
                contentDescription = text,
                modifier = Modifier.size(60.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            // Texto centrado para cada servicio
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    color = Color(0xFF5E5656),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ServicesScreenPreview() {
    ServicesScreen()
}
