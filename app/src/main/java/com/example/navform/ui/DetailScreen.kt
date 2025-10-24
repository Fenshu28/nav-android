package com.example.navform.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun DetailScreen(characterId: Int, characterName: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Detalles del Personaje", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))

        // Placeholder for image - in a real app, you'd fetch the character details
        // including the image URL using the characterId
        AsyncImage(
            model = "https://via.placeholder.com/200", // Placeholder image
            contentDescription = "$characterName image",
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "ID: $characterId", fontSize = 18.sp)
        Text(text = "Nombre: $characterName", fontSize = 18.sp)
        // In a real app, you'd display more details like description, comics, etc.
        Text(text = "Descripción: [Descripción del personaje aquí]", fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
    }
}