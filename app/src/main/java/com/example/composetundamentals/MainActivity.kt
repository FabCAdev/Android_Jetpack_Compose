package com.example.composetundamentals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Un tema básico para los colores por defecto
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    // Scaffold es la estructura básica de la pantalla
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        // 1. Encabezado (TopBar)
        topBar = { Header() },
        // 2. Pie de página (BottomBar)
        bottomBar = { Footer() }
    ) { innerPadding ->
        // Contenido Principal (dentro del padding del Scaffold)
        MainContent(modifier = Modifier.padding(innerPadding))
    }
}

// --- COMPONENTES ---

// 1. ENCABEZADO (Header)
@Composable
fun Header() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color(0xFF80FFFF)), // Cyan claro
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Encabezado",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

// 2. PIE DE PÁGINA (Footer)
@Composable
fun Footer() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color.Magenta), // Magenta
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Pie de página",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

// --- CONTENIDO PRINCIPAL ---
@Composable
fun MainContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.LightGray) // Fondo gris para la lista
    ) {
        // 3. SECCIÓN DE CAJAS (Row con pesos)
        BoxesSection(modifier = Modifier.weight(1f)) // Toma el espacio disponible

        // 4. LISTA DE ELEMENTOS (LazyColumn)
        ListSection(modifier = Modifier.weight(2f)) // Toma el doble de espacio
    }
}

// 3. SECCIÓN DE CAJAS (Caja 1 amarilla y Caja 2 verde)
@Composable
fun BoxesSection(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp) // Margen externo
    ) {
        // Caja 1 (Amarilla)
        ItemBox(
            title = "Caja 1",
            color = Color(0xFFFFFF80), // Amarillo claro
            modifier = Modifier.weight(1f) // Mitad del ancho
        )
        Spacer(modifier = Modifier.width(16.dp)) // Espacio entre cajas
        // Caja 2 (Verde)
        ItemBox(
            title = "Caja 2",
            color = Color(0xFF80FF80), // Verde claro
            modifier = Modifier.weight(1f) // Otra mitad del ancho
        )
    }
}

// Componente genérico para las cajas (título + botón)
@Composable
fun ItemBox(title: String, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(color, shape = RoundedCornerShape(8.dp)) // Esquinas redondeadas
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { /* Acción */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF506090)), // Color del botón
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Acción")
        }
    }
}

// 4. LISTA DE ELEMENTOS
@Composable
fun ListSection(modifier: Modifier = Modifier) {
    val alimentos = listOf("Hamburguesa", "Pizza", "Tacos", "Sushi")

    Column(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Text(
            text = "Lista de Elementos",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // LazyColumn para que sea "scrollable"
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre elementos
        ) {
            items(alimentos) { alimento ->
                ListElement(text = alimento)
            }
        }
    }
}

// Componente para un solo elemento de la lista (icono + texto)
@Composable
fun ListElement(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Gray, shape = RoundedCornerShape(20.dp)) // Gris oscuro redondeado
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.List,
            contentDescription = "Icono Lista",
            tint = Color.Black,
            modifier = Modifier.padding(end = 16.dp)
        )
        Text(text = text, fontSize = 16.sp, color = Color.Black)
    }
}

// --- PREVIEW ---
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FinalDesignPreview() {
    MaterialTheme {
        MainScreen()
    }
}