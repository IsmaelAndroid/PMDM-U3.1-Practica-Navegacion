package com.pmdm.navegacion

import android.content.Intent
import android.net.Uri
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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink

// ═════════════════════════════════════════════════════════════════════════
// EJEMPLO 4 · §5 DEEP LINKS: QUE LA APP SE ABRA DESDE FUERA
//
//   Un deep link (enlace profundo) es una URL que abre la app DIRECTAMENTE en una pantalla:
//       ismaelagenda://ficha/3   →  la app se abre en el detalle de la ficha 3
//
//   Necesita DOS declaraciones (si falta una, no funciona):
//     1) AndroidManifest.xml → <intent-filter> VIEW + DEFAULT + BROWSABLE + <data scheme/host>
//        Lo lee ANDROID: "¿qué app abre ismaelagenda://…?"
//        Sin él: Android no sabe que existimos ("no hay app que abra este enlace").
//     2) El grafo → deepLinks = listOf(navDeepLink { uriPattern = "ismaelagenda://ficha/{id}" })
//        Lo lee NAVIGATION: "¿a qué pantalla voy y qué hueco es el id?"
//        Sin él: la app se abre… pero se queda en "inicio".
//
//   Probar desde el PC (terminal de Android Studio, con el emulador encendido):
//       adb shell am start -a android.intent.action.VIEW -d ismaelagenda://ficha/3
// ═════════════════════════════════════════════════════════════════════════

class Ejemplo4Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // No hay que leer intent.data a mano: el NavController lo mira solo al crear el grafo
        setContent { MaterialTheme { Ejemplo4() } }
    }
}

@Composable
fun Ejemplo4() {
    val nav = rememberNavController()
    val ctx = LocalContext.current

    NavHost(nav, startDestination = "inicio") {

        composable("inicio") {
            Pantalla("Ej. 4 · Deep links") {
                Text("Desde el PC:\nadb shell am start -a android.intent.action.VIEW -d ismaelagenda://ficha/3")
                // Simulamos lo que haría un QR o un correo: lanzar un Intent IMPLÍCITO con la URL.
                // Nadie le dice a Android qué Activity abrir: lo decide el intent-filter del Manifest.
                Button({ ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("ismaelagenda://ficha/2"))) },
                    Modifier.fillMaxWidth()) { Text("Abrir ismaelagenda://ficha/2") }
                // TODO 4A.3 — Botón "Abrir ismaelagenda://acerca"
            }
        }

        composable(
            route = "detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
            // SEGUNDA declaración: el patrón de URL que lleva a este destino.
            // El {id} de la URL rellena el argumento "id" (mismo nombre que en navArgument).
            deepLinks = listOf(navDeepLink { uriPattern = "ismaelagenda://ficha/{id}" })
        ) { entrada ->
            val id = entrada.arguments?.getInt("id") ?: 0
            val ficha = AGENDA.firstOrNull { it.id == id }   // desde fuera puede llegar CUALQUIER id → firstOrNull
            Pantalla("Detalle (deep link)") {
                Text("Argumento recibido: id = $id")
                Text(ficha?.nombre ?: "No existe ninguna ficha con id $id", style = MaterialTheme.typography.headlineSmall)
                ficha?.let { Text(it.telefono) }
                // Al entrar por deep link, Navigation crea la pila "inicio > detalle" → Volver lleva a inicio
                Button({ nav.popBackStack() }) { Text("Volver") }
            }
        }

        // TODO 4A.2 — Destino "acerca" con su deep link ismaelagenda://acerca
        // TODO 4B.2 — Destino "buscar?texto={texto}" con su deep link
    }
}

// ═════════════════════════════════════════════════════════════════════════
// EJERCICIO 4A (en clase, con el profesor) · Un segundo deep link
//   Queremos que ismaelagenda://acerca abra una pantalla "Acerca de".
//   TODO 4A.1  AndroidManifest.xml: dentro del mismo intent-filter añade
//                  <data android:scheme="ismaelagenda" android:host="acerca" />
//   TODO 4A.2  Grafo: composable("acerca", deepLinks = listOf(navDeepLink { uriPattern = "ismaelagenda://acerca" })) {
//                  Pantalla("Acerca de") { Text("NavegacionLab · PMDM U3.1") }
//              }
//   TODO 4A.3  Botón en "inicio" que lance Intent(Intent.ACTION_VIEW, Uri.parse("ismaelagenda://acerca")).
//   Prueba:    adb shell am start -a android.intent.action.VIEW -d ismaelagenda://acerca
//   Experimento: quita SOLO el <data host="acerca"> → ¿qué dice adb?  Ponlo y quita SOLO el navDeepLink
//              → ¿dónde se queda la app?  (son las dos declaraciones de la teoría)
//
// EJERCICIO 4B (tú solo) · Deep link con parámetro opcional (une §4 y §5)
//   Queremos ismaelagenda://buscar?texto=lu  → lista las fichas cuyo nombre contiene "lu".
//   TODO 4B.1  AndroidManifest.xml: <data android:scheme="ismaelagenda" android:host="buscar" />
//   TODO 4B.2  Grafo: composable con
//                  route     = "buscar?texto={texto}"
//                  arguments = listOf(navArgument("texto") { type = NavType.StringType; nullable = true; defaultValue = null })
//                  deepLinks = listOf(navDeepLink { uriPattern = "ismaelagenda://buscar?texto={texto}" })
//              Lee  val texto = entrada.arguments?.getString("texto")  y pinta un Text por cada ficha de
//                  AGENDA.filter { texto == null || it.nombre.contains(texto, ignoreCase = true) }
//   Prueba (las comillas son necesarias por el ?):
//       adb shell "am start -a android.intent.action.VIEW -d 'ismaelagenda://buscar?texto=lu'"   → Luis y Lucía
//       adb shell am start -a android.intent.action.VIEW -d ismaelagenda://buscar               → las 4 fichas
// ═════════════════════════════════════════════════════════════════════════
