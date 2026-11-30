# PMDM U3.1 · Práctica guiada: Navegación (grafo, argumentos y deep links)

Proyecto de Android Studio para la práctica guiada del tema 3.1. Teoría:
[PMDM-U3.1 Navegación: grafo, argumentos y deep links](https://revilofe.github.io/section5/u03/teoria/PMDM-U3.1.-NavegacionGrafoArgumentosYDeepLinks/)

## Cómo empezar

1. Descarga el proyecto (**Code › Download ZIP**, o `git clone`) y ábrelo en Android Studio con **File › Open**.
2. Espera a que Gradle termine y pulsa ▶. El proyecto compila y funciona tal cual.
3. Abre **View › Tool Windows › TODO** para ver la lista de ejercicios.

## Qué hay dentro

La app es un menú con 4 mini-apps. Cada una está en **un solo fichero** que contiene su Activity y su NavHost:

| Ejemplo | Teoría | Fichero | Ejercicios |
|---|---|---|---|
| 1 · Grafo y argumento `id` | §2 | `Ejemplo1Grafo.kt` | TODO 1A, 1B |
| 2 · La pila | §3 | `Ejemplo2Pila.kt` | TODO 2A, 2B |
| 3 · Nulabilidad | §4 | `Ejemplo3Nulabilidad.kt` | TODO 3A, 3B |
| 4 · Deep links | §5 | `Ejemplo4DeepLinks.kt` + `AndroidManifest.xml` | TODO 4A, 4B |

Al final de cada fichero están los enunciados:

- **Ejercicio A**: lo hacemos juntos en clase.
- **Ejercicio B**: lo haces tú solo.

## Probar los deep links

Con el emulador encendido, escribe esto en la Terminal de Android Studio:

```
adb shell am start -a android.intent.action.VIEW -d ismaelagenda://ficha/3
```
