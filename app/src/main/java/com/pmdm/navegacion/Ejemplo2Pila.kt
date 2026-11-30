package com.pmdm.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// ═════════════════════════════════════════════════════════════════════════
// EJEMPLO 2 · §3 LA PILA (back stack): EMPUJAR Y DESAPILAR
//
//   · Cada nav.navigate(...)   EMPUJA (push) una pantalla encima de la pila.
//   · nav.popBackStack()       DESAPILA (pop) la de arriba.
//   · El botón ATRÁS del móvil hace lo mismo que popBackStack() → no hay que programarlo.
//   · La pila se puede LEER: nav.currentBackStack es un Flow → .collectAsState() para pintarla.
//
//   Pantalla:  [ contador + rutas de la pila ]   ← arriba, siempre visible
//              [ botones Empujar / Desapilar  ]
//              [ ─── el NavHost (lo que cambia) ─── ]
// ═════════════════════════════════════════════════════════════════════════

class Ejemplo2Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Ejemplo2() } }
    }
}

@Composable
fun Ejemplo2() {
    val nav = rememberNavController()
    // Leemos la pila en directo: cada vez que cambie, Compose repinta esta pantalla
    val pila by nav.currentBackStack.collectAsState()

    Pantalla("Ej. 2 · La pila") {
        // OJO: la 1ª entrada es el propio GRAFO (route = null) → por eso con solo "inicio" ya hay 2
        Text("Pantallas en la pila: ${pila.size}")
        Text(pila.joinToString(" > ") { it.destination.route ?: "(grafo)" })
        // Fíjate: la pila guarda la PLANTILLA "detalle/{id}"; el id concreto va en entrada.arguments

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button({ nav.navigate("detalle/${pila.size}") }) { Text("Empujar") }  // push
            Button({ nav.popBackStack() }) { Text("Desapilar") }                  // pop (TODO 2A.1)
        }
        // TODO 2A.2 — Botón "Volver a inicio" (desapila todo lo que hay encima de inicio)
        // TODO 2B.2 — Botón "Acerca (limpiando)"
        HorizontalDivider()

        // El NavHost ocupa el resto de la pantalla. Sin NavHost, navigate() lanzaría una excepción.
        NavHost(nav, startDestination = "inicio", modifier = Modifier.weight(1f)) {
            composable("inicio") {
                Text("Pantalla INICIO", style = MaterialTheme.typography.headlineSmall)
            }
            composable("detalle/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entrada ->
                Text("Pantalla DETALLE ${entrada.arguments?.getInt("id")}", style = MaterialTheme.typography.headlineSmall)
            }
            // TODO 2B.1 — Destino "acerca"
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════
// EJERCICIO 2A (en clase, con el profesor) · Controlar la pila
//   Experimento previo: con solo "inicio" en pantalla pulsa "Desapilar". ¿Qué pasa?
//   → "Pantallas en la pila: 0": hemos sacado hasta "inicio" (y el grafo). La pantalla se queda
//     congelada y, si ahora pulsas "Empujar", la pila queda (grafo) > detalle/{id}… ¡sin inicio debajo!
//   TODO 2A.1  Protege "Desapilar": que solo esté activo si hay algo DEBAJO de la pantalla actual →
//              Button(onClick = …, enabled = pila.size > 2)
//              (2 = grafo + inicio. Es lo mismo que comprobar nav.previousBackStackEntry != null,
//               pero pila sí es un estado de Compose y el botón se repinta solo)
//   TODO 2A.2  Botón "Volver a inicio": nav.popBackStack("inicio", inclusive = false)
//              → saca TODO lo que hay encima de "inicio" de un golpe (inclusive = false: inicio se queda).
//   Prueba:    empuja 4 detalles → "Volver a inicio" → la pila vuelve a 2.
//
// EJERCICIO 2B (tú solo) · Navegar LIMPIANDO la pila (popUpTo)
//   TODO 2B.1  Añade al NavHost un destino "acerca" que muestre Text("Pantalla ACERCA").
//   TODO 2B.2  Botón "Acerca (limpiando)":
//                  nav.navigate("acerca") { popUpTo("inicio") }
//              popUpTo("inicio") = "antes de empujar acerca, desapila hasta inicio".
//   Prueba:    empuja 3 detalles y pulsa "Acerca (limpiando)". La pila debe quedar:
//              (grafo) > inicio > acerca   (tamaño 3, no 6). Pulsa Atrás: vuelves a inicio.
//   Piensa:    ¿en qué pantalla de una app real usarías esto? (pista: tras hacer login).
// ═════════════════════════════════════════════════════════════════════════
