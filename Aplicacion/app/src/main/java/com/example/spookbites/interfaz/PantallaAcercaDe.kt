package com.example.spookbites.interfaz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaAcercaDe() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Spookbites", fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 32.sp)
        Text(
            "Comunidad de relatos cortos de terror y relatos.",
            textAlign = TextAlign.Center
        )
        Text("¡Versión 1.5!", color = MaterialTheme.colorScheme.primary)
        Text(
            "Daniel Torres Moreno\n2º DAM · IES Virgen del Carmen",
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaAcercaDePreview() {
    PantallaAcercaDe()
}