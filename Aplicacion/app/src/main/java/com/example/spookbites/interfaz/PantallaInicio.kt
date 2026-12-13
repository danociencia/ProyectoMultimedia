package com.example.spookbites.interfaz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spookbites.datos.RelatoRepository
import com.example.spookbites.model.Relato

@Composable
fun PantallaInicio(
    relatos: List<Relato>,
    onRelatoClick: (Relato) -> Unit
) {
    val destacado = relatos.maxByOrNull { it.views }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            "Bienvenido a Spookbites",
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Text(
            "¡Terror en tu movil!",
            fontStyle = FontStyle.Italic,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Text(
            "El más leído",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp)
        )
        if (destacado != null) {
            RelatoCard(relato = destacado, onClick = { onRelatoClick(destacado) })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaInicioPreview() {
    PantallaInicio(relatos = RelatoRepository.getRelatos(), onRelatoClick = {})
}