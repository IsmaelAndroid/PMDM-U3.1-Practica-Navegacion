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
// EJEMPLO 1 · §2 EL GRAFO: RUTAS CON ARGUMENTO (el famoso id)
//
//   La RUTA es el CONTRATO: "detalle/{id}" dice "para abrirme necesito un id".
//     · {id} es un HUECO en la PLANTILLA de la ruta.
//     · Al navegar NO se escribe la plantilla, se escribe la ruta RESUELTA: "detalle/3".
//     · navArgument("id") { type = NavType.IntType } fija el TIPO del hueco.
//     · En el destino se lee con entrada.arguments?.getInt("id") ?: 0
//
//   Recorrido del id:  lista ──navigate("detalle/3")──▶ NavHost busca "detalle/{id}"
//                      ──▶ mete id=3 en un Bundle ──▶ el destino lo lee con getInt("id")
// ═════════════════════════════════════════════════════════════════════════

class Ejemplo1Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Ejemplo1() } }
    }
}

@Composable
fun Ejemplo1() {
    // 1) El "mando" de la navegación: sabe ir a otra ruta (navigate) y volver (popBackStack)
    val nav = rememberNavController()

    // 2) El GRAFO: todas las pantallas (destinos) y por cuál se empieza
    NavHost(navController = nav, startDestination = "inicio") {

        // ── Destino "inicio": ruta SIN argumentos ───────────────────────────
        composable("inicio") {
            Pantalla("Ej. 1 · Agenda") {
                AGENDA.forEach { ficha ->
                    // El id VIAJA DENTRO DE LA RUTA: "detalle/" + 1, 2, 3…
                    Button({ nav.navigate("detalle/${ficha.id}") }, Modifier.fillMaxWidth()) {
                        Text(ficha.nombre)
                    }
                }
                // TODO 1A.3 — Botón "Saludar a Ana" que navegue a "saludo/Ana"
            }
        }

        // ── Destino "detalle/{id}": ruta CON argumento ──────────────────────
        composable(
            route = "detalle/{id}",                                         // PLANTILLA con el hueco {id}
            arguments = listOf(navArgument("id") { type = NavType.IntType }) // el hueco "id" es un Int
        ) { entrada ->                                                      // entrada = esta pantalla en la pila
            // Leemos el argumento del Bundle. "?:" por si no llegara (lo vemos a fondo en el Ejemplo 3)
            val id = entrada.arguments?.getInt("id") ?: 0
            // Aquí el id siempre existe porque solo navegamos desde la lista → first() es seguro… de momento
            val ficha = AGENDA.first { it.id == id }

            Pantalla("Detalle") {
                Text("Argumento recibido: id = $id")
                Text(ficha.nombre, style = MaterialTheme.typography.headlineSmall)
                Text(ficha.telefono)
                // TODO 1B.1 — Botón "Siguiente ficha" (solo si NO es la última)
                Button({ nav.popBackStack() }) { Text("Volver") }   // desapila: volvemos a "inicio"
            }
        }

        // TODO 1A.1 — Destino "saludo/{nombre}" con un argumento de tipo String
    }
}

// ═════════════════════════════════════════════════════════════════════════
// EJERCICIO 1A (en clase, con el profesor) · Un argumento de tipo String
//   Queremos una pantalla que salude: la ruta "saludo/Ana" muestra "¡Hola, Ana!".
//   TODO 1A.1  Añade al NavHost un composable con route = "saludo/{nombre}" y
//              arguments = listOf(navArgument("nombre") { type = NavType.StringType }).
//   TODO 1A.2  Dentro, lee el argumento con entrada.arguments?.getString("nombre") ?: "desconocido"
//              y muestra Pantalla("Saludo") { Text("¡Hola, $nombre!") }.
//   TODO 1A.3  En "inicio", añade un botón "Saludar a Ana" → nav.navigate("saludo/Ana").
//   Prueba:    pulsa el botón. Después cambia "saludo/Ana" por "saludo/{nombre}" (la PLANTILLA):
//              ¿qué sale? → ¡Hola, {nombre}!  Se navega con la ruta RESUELTA, nunca con la plantilla.
//
// EJERCICIO 1B (tú solo) · Reutilizar el mismo destino con otro id
//   TODO 1B.1  En "detalle", añade un botón "Siguiente ficha" que navegue a "detalle/${id + 1}".
//              Muéstralo SOLO si id < AGENDA.size (si no, en la última ficha la app reventaría).
//   Prueba:    entra en Ana y pulsa "Siguiente" 3 veces. Ahora pulsa Atrás: ¿por dónde vuelves?
//              (Pista: cada navigate apila una pantalla nueva → lo estudiamos en el Ejemplo 2).
// ═════════════════════════════════════════════════════════════════════════
