package com.pmdm.navegacion

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

// ═════════════════════════════════════════════════════════════════════════
// PRÁCTICA GUIADA PMDM U3.1 · Navegación: grafo, argumentos y deep links
//
// Cada ejemplo es una MINI-APP independiente (su Activity + su NavHost) en un solo fichero.
// Al final de cada fichero tienes dos ejercicios:
//     A → lo hacemos juntos en clase      B → lo haces tú solo
//
//   Ejemplo 1 · §2 El grafo y el argumento id   → Ejemplo1Grafo.kt        (TODO 1A, 1B)
//   Ejemplo 2 · §3 La pila                      → Ejemplo2Pila.kt         (TODO 2A, 2B)
//   Ejemplo 3 · §4 Nulabilidad                  → Ejemplo3Nulabilidad.kt  (TODO 3A, 3B)
//   Ejemplo 4 · §5 Deep links                   → Ejemplo4DeepLinks.kt    (TODO 4A, 4B)
//                                                 + AndroidManifest.xml
//   View › Tool Windows › TODO te los lista todos.
// ═════════════════════════════════════════════════════════════════════════

/** El menú NO usa Navigation: abre cada ejemplo con un Intent explícito (tema 2.2). */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Menu() } }
    }
}

@Composable
fun Menu() {
    val ctx = LocalContext.current
    // Pequeña función local para no repetir el Intent cuatro veces
    fun abrir(destino: Class<*>) = ctx.startActivity(Intent(ctx, destino))

    Pantalla("NavegacionLab · U3.1") {
        Button({ abrir(Ejemplo1Activity::class.java) }, Modifier.fillMaxWidth()) { Text("1 · Grafo y argumento id (§2)") }
        Button({ abrir(Ejemplo2Activity::class.java) }, Modifier.fillMaxWidth()) { Text("2 · La pila (§3)") }
        Button({ abrir(Ejemplo3Activity::class.java) }, Modifier.fillMaxWidth()) { Text("3 · Nulabilidad (§4)") }
        Button({ abrir(Ejemplo4Activity::class.java) }, Modifier.fillMaxWidth()) { Text("4 · Deep links (§5)") }
    }
}
