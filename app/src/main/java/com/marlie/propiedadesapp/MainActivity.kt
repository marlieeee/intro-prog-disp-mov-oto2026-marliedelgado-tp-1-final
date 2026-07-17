package com.marlie.propiedadesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.marlie.propiedadesapp.ui.theme.PropiedadesAppTheme

// ---------- Modelo de datos ----------

enum class TipoPropiedad(val etiqueta: String) {
    CASA("Casa"),
    APARTAMENTO("Apartamento"),
    DUPLEX("Dúplex"),
    TERRENO("Terreno")
}

data class Propiedad(
    val direccion: String,
    val tipo: TipoPropiedad,
    val precio: String,
    val superficie: String,
    val habitaciones: String
)

// ---------- Activity principal ----------

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PropiedadesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        PropiedadesApp()
                    }
                }
            }
        }
    }
}

// ---------- Pantalla principal ----------

@Composable
fun PropiedadesApp() {
    // Estado del formulario
    var direccion by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf(TipoPropiedad.CASA) }
    var precio by remember { mutableStateOf("") }
    var superficie by remember { mutableStateOf("") }
    var habitaciones by remember { mutableStateOf("") }

    // Lista observable de propiedades registradas
    val propiedades = remember { emptyList<Propiedad>().toMutableStateList() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        FormularioDePropiedad(
            direccion = direccion,
            tipo = tipo,
            precio = precio,
            superficie = superficie,
            habitaciones = habitaciones,
            onDireccionChange = { direccion = it },
            onTipoChange = { tipo = it },
            onPrecioChange = { precio = it },
            onSuperficieChange = { superficie = it },
            onHabitacionesChange = { habitaciones = it },
            onAgregarPropiedad = {
                if (direccion.isNotBlank()) {
                    propiedades.add(
                        Propiedad(direccion, tipo, precio, superficie, habitaciones)
                    )
                    // Limpiar el formulario después de agregar
                    direccion = ""
                    tipo = TipoPropiedad.CASA
                    precio = ""
                    superficie = ""
                    habitaciones = ""
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        ListaDePropiedades(
            propiedades = propiedades,
            onEliminar = { propiedades.remove(it) }
        )
    }
}

// ---------- Formulario de ingreso ----------

@Composable
fun FormularioDePropiedad(
    direccion: String,
    tipo: TipoPropiedad,
    precio: String,
    superficie: String,
    habitaciones: String,
    onDireccionChange: (String) -> Unit,
    onTipoChange: (TipoPropiedad) -> Unit,
    onPrecioChange: (String) -> Unit,
    onSuperficieChange: (String) -> Unit,
    onHabitacionesChange: (String) -> Unit,
    onAgregarPropiedad: () -> Unit
) {
    Column {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Registro de Propiedades",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = direccion,
            onValueChange = onDireccionChange,
            label = { Text("Dirección") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        // Selector de tipo de propiedad
        Text(
            text = "Tipo de propiedad:",
            style = MaterialTheme.typography.labelLarge
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(TipoPropiedad.entries.toList()) { opcion ->
                if (opcion == tipo) {
                    Button(onClick = { onTipoChange(opcion) }) {
                        Text(opcion.etiqueta)
                    }
                } else {
                    OutlinedButton(onClick = { onTipoChange(opcion) }) {
                        Text(opcion.etiqueta)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = precio,
            onValueChange = onPrecioChange,
            label = { Text("Precio (Gs.)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = superficie,
            onValueChange = onSuperficieChange,
            label = { Text("Superficie (m²)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = habitaciones,
            onValueChange = onHabitacionesChange,
            label = { Text("Número de habitaciones") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = onAgregarPropiedad,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar propiedad")
        }
    }
}

// ---------- Lista de propiedades (LazyColumn) ----------

@Composable
fun ListaDePropiedades(
    propiedades: List<Propiedad>,
    onEliminar: (Propiedad) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(propiedades) { propiedad ->
            TarjetaDePropiedad(
                propiedad = propiedad,
                onEliminar = { onEliminar(propiedad) }
            )
        }
    }
}

// ---------- Ítem de la lista (Card con LazyRow) ----------

@Composable
fun TarjetaDePropiedad(
    propiedad: Propiedad,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Dirección destacada en la parte superior
            Text(
                text = propiedad.direccion,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))

            // LazyRow con los demás datos de la propiedad
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                item { InfoPropiedad("Tipo", propiedad.tipo.etiqueta) }
                item { InfoPropiedad("Precio", "Gs. ${propiedad.precio}") }
                item { InfoPropiedad("Superficie", "${propiedad.superficie} m²") }
                item { InfoPropiedad("Habitaciones", propiedad.habitaciones) }
            }
            Spacer(modifier = Modifier.height(12.dp))

            // Botón de eliminación en la parte inferior del ítem
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onEliminar,
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) {
                    Text("Eliminar")
                }
            }
        }
    }
}

// ---------- Dato individual dentro del LazyRow ----------

@Composable
fun InfoPropiedad(etiqueta: String, valor: String) {
    Column {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = valor,
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.width(4.dp))
    }
}

// ---------- Previews ----------

@Preview(showBackground = true)
@Composable
fun PropiedadesAppPreview() {
    PropiedadesAppTheme {
        PropiedadesApp()
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaDePropiedadPreview() {
    PropiedadesAppTheme {
        TarjetaDePropiedad(
            propiedad = Propiedad(
                direccion = "Avda. España 1234, Asunción",
                tipo = TipoPropiedad.CASA,
                precio = "850.000.000",
                superficie = "240",
                habitaciones = "4"
            ),
            onEliminar = {}
        )
    }
}
