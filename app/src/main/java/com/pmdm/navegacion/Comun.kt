package com.pmdm.navegacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ═════════════════════════════════════════════════════════════════════════
// Código COMÚN a todos los ejemplos (no hay nada de navegación aquí).
// ═════════════════════════════════════════════════════════════════════════

/** Modelo mínimo de la agenda. email es String? → puede NO tener email (Ejemplo 3). */
data class Ficha(val id: Int, val nombre: String, val telefono: String, val email: String? = null)

/** Datos en memoria. Fíjate: los id van del 1 al 4. ¿Qué pasará si alguien pide la ficha 99? */
val AGENDA = listOf(
    Ficha(1, "Ana Ruiz", "600 111 111", "ana@agenda.es"),
    Ficha(2, "Luis Pérez", "600 222 222"),
    Ficha(3, "Manolo Alcántara", "600 333 333", "manolo@agenda.es"),
    Ficha(4, "Lucía Gómez", "600 444 444"),
)

/**
 * "Plantilla" de pantalla para escribir menos: Scaffold + columna con margen + título.
 * Uso:  Pantalla("Título") { Text("…"); Button(…) { … } }
 */
@Composable
fun Pantalla(titulo: String, contenido: @Composable ColumnScope.() -> Unit) {
    Scaffold { relleno ->                                  // relleno = hueco de las barras del sistema
        Column(
            Modifier.fillMaxSize().padding(relleno).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(titulo, style = MaterialTheme.typography.headlineMedium)
            contenido()
        }
    }
}
