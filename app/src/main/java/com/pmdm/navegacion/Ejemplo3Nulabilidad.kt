package com.pmdm.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// ═════════════════════════════════════════════════════════════════════════
// EJEMPLO 3 · §4 ARGUMENTOS QUE NO EXISTEN: NULABILIDAD
//
//   Un deep link, un test o un compañero bromista puede navegar a "detalle/99".
//   Si el código hace AGENDA[99] o AGENDA.first { … } → la app REVIENTA.
//   Regla: todo argumento (y todo extra) se lee CON VALOR POR DEFECTO.
//
//   Dos barreras:
//     1) entrada.arguments?.getInt("id") ?: 0     → arguments puede ser null  (?.  y  ?:)
//     2) AGENDA.firstOrNull { it.id == id }      → devuelve Ficha? (null si no está) en vez de explotar
//   Y luego se pinta con  ficha?.nombre ?: "mensaje"   y   ficha?.let { … }
// ═════════════════════════════════════════════════════════════════════════

class Ejemplo3Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Ejemplo3() } }
    }
}

@Composable
fun Ejemplo3() {
    val nav = rememberNavController()
    NavHost(nav, startDestination = "inicio") {

        composable("inicio") {
            Pantalla("Ej. 3 · Nulabilidad") {
                Button({ nav.navigate("detalle/1") }, Modifier.fillMaxWidth()) { Text("Ficha 1 (existe)") }
                Button({ nav.navigate("detalle/99") }, Modifier.fillMaxWidth()) { Text("Ficha 99 (NO existe)") }
                // TODO 3A.3 — Botón "Ficha 2 con nota" → "detalle/2?nota=urgente"
                // TODO 3B.2 — Botón "Ficha al azar"
            }
        }

        composable(
            route = "detalle/{id}",                                          // TODO 3A.1 (ruta)
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                // TODO 3A.1 (argumento "nota")
            )
        ) { entrada ->
            val id = entrada.arguments?.getInt("id") ?: 0        // barrera 1: nunca null
            val ficha = AGENDA.firstOrNull { it.id == id }       // barrera 2: Ficha? → null si no existe
            // ❌ Prueba en clase: cambia firstOrNull por first, pulsa "Ficha 99" y mira el Logcat:
            //    NoSuchElementException → la app se cierra. Luego déjalo como estaba.
            // TODO 3A.2 — Lee el argumento "nota" (String?)

            Pantalla("Detalle") {
                Text("Argumento recibido: id = $id")
                // ?. → si ficha es null, no intenta leer nombre (da null)
                // ?: → "si lo de la izquierda es null, usa lo de la derecha"
                Text(ficha?.nombre ?: "No existe ninguna ficha con id $id", style = MaterialTheme.typography.headlineSmall)
                // ?.let { } → este bloque SOLO se ejecuta si ficha no es null
                ficha?.let { Text(it.telefono) }
                // TODO 3A.2 — Muestra la nota o "(sin nota)"
                // TODO 3B.1 — Muestra el email (o "Sin email") solo si la ficha existe
                Button({ nav.popBackStack() }) { Text("Volver") }
            }
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════
// EJERCICIO 3A (en clase, con el profesor) · Un argumento OPCIONAL y NULABLE
//   Queremos poder abrir "detalle/2?nota=urgente" pero que "detalle/1" (sin nota) siga funcionando.
//   TODO 3A.1  Cambia la ruta a "detalle/{id}?nota={nota}"   (lo que va tras ? es OPCIONAL)
//              y añade el argumento:
//                  navArgument("nota") { type = NavType.StringType; nullable = true; defaultValue = null }
//   TODO 3A.2  Léelo:  val nota: String? = entrada.arguments?.getString("nota")
//              y muéstralo:  Text("Nota: ${nota ?: "(sin nota)"}")
//   TODO 3A.3  En "inicio", botón "Ficha 2 con nota" → nav.navigate("detalle/2?nota=urgente").
//   Prueba:    Ficha 1 → "(sin nota)" · Ficha 2 con nota → "urgente" · Ficha 99 → no revienta.
//   Piensa:    ¿por qué el id va con / y la nota con ? ?  (id obligatorio, nota opcional)
//
// EJERCICIO 3B (tú solo) · Un campo nulable del modelo
//   En Comun.kt, Ficha tiene  val email: String?  (Luis y Lucía NO tienen email).
//   TODO 3B.1  En el detalle, SOLO si la ficha existe, muestra su email o "Sin email".
//              Pista: ficha?.let { Text(it.email ?: "Sin email") }
//   TODO 3B.2  En "inicio", botón "Ficha al azar" → nav.navigate("detalle/${(1..6).random()}")
//   Prueba:    pulsa varias veces "Ficha al azar": deben salir los 3 casos
//              (con email · sin email · ficha que no existe) y la app NUNCA se cierra.
// ═════════════════════════════════════════════════════════════════════════
