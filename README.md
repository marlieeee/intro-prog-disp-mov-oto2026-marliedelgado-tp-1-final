# PropiedadesApp — Registro de Propiedades Inmobiliarias

**Trabajo Práctico 1 - Final** — 232 Introducción a la Programación para Dispositivos Móviles (UAA, Prof. Lic. Diego Bonnin)

Aplicación Android para registrar propiedades inmobiliarias en venta o alquiler, desarrollada en **Kotlin** con **Jetpack Compose**.

## Funcionalidades

- Registro de propiedades con: dirección, tipo (casa, apartamento, dúplex, terreno), precio, superficie y número de habitaciones.
- Formulario de ingreso en la parte superior de la pantalla.
- Lista vertical de propiedades (`LazyColumn`) debajo del formulario.
- Cada ítem de la lista muestra la dirección destacada arriba, un `LazyRow` con los demás datos, y un botón **Eliminar** en la parte inferior.
- Eliminación individual de propiedades.
- Tema personalizado (Material Theme Builder) con soporte de **modo claro y oscuro** (sigue el modo del sistema).

## Estructura del proyecto

```
app/src/main/java/com/marlie/propiedadesapp/
├── MainActivity.kt          → Activity principal, modelo de datos y composables:
│   ├── TipoPropiedad        → enum class con los tipos de propiedad
│   ├── Propiedad            → data class con los datos de cada propiedad
│   ├── PropiedadesApp       → pantalla principal (estado del formulario y de la lista)
│   ├── FormularioDePropiedad→ formulario de ingreso de datos
│   ├── ListaDePropiedades   → LazyColumn con las propiedades registradas
│   ├── TarjetaDePropiedad   → Card de cada ítem (dirección + LazyRow + botón eliminar)
│   └── InfoPropiedad        → composable para cada dato dentro del LazyRow
└── ui/theme/
    ├── Color.kt             → paleta generada con Material Theme Builder
    ├── Theme.kt             → esquemas de color claro/oscuro y MaterialTheme
    └── Type.kt              → tipografía Material 3
```

## Arquitectura

Se aplica **state hoisting**: el estado (campos del formulario y lista de propiedades) vive en `PropiedadesApp` y se pasa hacia abajo junto con callbacks (`onXChange`, `onAgregarPropiedad`, `onEliminar`). La lista usa `toMutableStateList()` para que Compose recomponga automáticamente al agregar o eliminar elementos.

## Requisitos

- Android Studio Ladybug o superior
- JDK 11+
- SDK mínimo: API 25 — SDK objetivo: API 35
- Kotlin 2.1.0, AGP 8.6.0, Compose BOM 2024.12.01

## Cómo ejecutar

1. Clonar el repositorio:
   ```
   git clone https://github.com/{usuario}/ipdm-oto-2025--{nombre_alumno}_propiedades.git
   ```
2. Abrir el proyecto en Android Studio (`File → Open`).
3. Esperar la sincronización de Gradle.
4. Seleccionar un emulador o dispositivo físico (API 25+).
5. Ejecutar con **Run ▶** (o `Shift + F10`).

Para probar el tema oscuro: en el emulador, `Configuración → Pantalla → Tema oscuro`, o desde Extended Controls → Settings → Dark theme.
