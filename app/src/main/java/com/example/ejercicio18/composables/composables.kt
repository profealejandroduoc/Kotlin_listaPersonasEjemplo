package com.example.ejercicio18.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio18.model.Persona

@Composable
fun listaPersonas(): List<Persona> {

    var lista=mutableListOf<Persona>()
    lista.add(Persona("Wacoldo","Soto",21))
    lista.add(Persona("Diogenes","Carrasco",36))
    lista.add(Persona("Amada","Cerda",56))
    lista.add(Persona("Tertuliano","Cruzat",67))
    return lista
}

@Composable
fun Inicio() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primary)
            .windowInsetsPadding(insets = WindowInsets.safeContent)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
                .padding(horizontal = 16.dp)
        ){
            Row(
                modifier = Modifier
                    .padding(horizontal = 10.dp, vertical = 16.dp)
                    //.background(color = Color.Green)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "LISTA DE PERSONAS",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold

                )
            }
            for (per in listaPersonas())
            {
                //Text(text = "NOMBRE: ${per.nombre} ${per.apellido} EDAD: ${per.edad}")
                formatearPersona(per)
            }
        }

    }


}
@Composable
fun formatearPersona(persona: Persona) {
    Column {
        Text(
            text="${persona.nombre} ${persona.apellido}",
            fontWeight = FontWeight.SemiBold,
            fontSize = 26.sp,
            modifier = Modifier.padding( 5.dp)

        )
        Text(
            text="EDAD: ${persona.edad}",
            modifier = Modifier.padding( 5.dp)
        )

        HorizontalDivider(Modifier.padding(5.dp), DividerDefaults.Thickness, DividerDefaults.color)

    }
}