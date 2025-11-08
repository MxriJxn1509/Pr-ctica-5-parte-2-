package com.example.appcitas

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HomeScreen() {
    val userName = "Nombre" // Aquí saldrá el nombre de la persona que esté iniciando sesión

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.fondo),
            contentDescription = "Fondo de pantalla",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp), // espacio lateral para tarjetas
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // --- Texto de bienvenida ---
            Text(
                text = "Bienvenido/a $userName 👋",
                color = Color(0xFF00489A),
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(80.dp))


            MenuCardWithImage(
                text = "Servicios",
                imageResId = R.drawable.icono_servicios,
                onClick = { /* asdfgtr */ }
            )

            Spacer(modifier = Modifier.height(55.dp))

            MenuCardWithImage(
                text = "Agendar cita",
                imageResId = R.drawable.icono_agendar,
                onClick = { }
            )

            Spacer(modifier = Modifier.height(55.dp))

            MenuCardWithImage(
                text = "Ver mis citas",
                imageResId = R.drawable.icono_ver,
                onClick = { }
            )

            Spacer(modifier = Modifier.height(55.dp))

            MenuCardWithImage(
                text = "Información",
                imageResId = R.drawable.icono_info,
                onClick = { }
            )

            Spacer(modifier = Modifier.weight(1f)) // sirve para llenar el espacio final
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
            .fillMaxWidth(0.85f) // ocupamos el 85% del ancho en cualquier pantalla que usemos
            .height(100.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFCFDBE4),
        shadowElevation = 8.dp // sombra para resaltar tarjeta al tocar o darle click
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
            Text(
                text = text,
                color = Color(0xFF5E5656),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold //
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
