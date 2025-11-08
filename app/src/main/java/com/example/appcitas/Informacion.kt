package com.example.appcitas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun InformacionScreen() {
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


        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))

            // Logo
            Image(
                painter = painterResource(id = R.drawable.icono_logo),
                contentDescription = "Logo MABERID",
                modifier = Modifier.size(270.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Texto principal
            Text(
                text = "MABERID",
                color = Color(0xFF333333),
                fontSize = 40.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(60.dp))

            // Lista de iconos con texto
            InfoItem(R.drawable.icono_telefono, "5000000000")
            Spacer(modifier = Modifier.height(25.dp))

            InfoItem(R.drawable.icono_correo, "contacto@maberid.com")
            Spacer(modifier = Modifier.height(25.dp))

            InfoItem(R.drawable.icono_redes, "Consultorio MABERID")
            Spacer(modifier = Modifier.height(25.dp))

            InfoItem(R.drawable.icono_ubi, "Calle Toluca #42, CDMX")
            Spacer(modifier = Modifier.height(25.dp))

            InfoItem(R.drawable.icono_reloj, "Lunes a Sábado 9:00–19:00")
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun InfoItem(imagen: Int, texto: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = imagen),
            contentDescription = texto,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.width(20.dp))
        Text(
            text = texto,
            color = Color(0xFF333333),
            fontSize = 22.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun InformacionScreenPreview() {
    InformacionScreen()
}
