Subir Pokédex M3 con Gengar #094
# 📱 Práctica de Interfaces Móviles: PokéDex M3 (Android Studio)

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84)
![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF)
![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4)
![Design](https://img.shields.io/badge/Design-Material%203%20%26%20Material%20You-FF6F00)
![Architecture](https://img.shields.io/badge/Architecture-MVVM%20%2B%20Repository-2E7D32)

**Autora / Cuenta:** Atziri0306  
**Repositorio:** https://github.com/Atziri0306/Pokédex-M3-Gengar  
**Enfoque del catálogo:** Priorización de **#094 Gengar** (Fantasma / Veneno) como primer registro en caché/respaldo y en la vista principal.

---

## 📌 Resumen del Proyecto

Este repositorio contiene la práctica individual de **Interfaces Móviles** desarrollada en **Android Studio** con **Kotlin**, **Jetpack Compose**, **Material 3 / Material You**, **Retrofit**, **Coil** y arquitectura **MVVM + Repository** con estrategia **Offline-First / Cache-First**.

---

## 🎯 1. Fase de Investigación y Arquitectura

- **Patrón Arquitectónico:** MVVM (`PokemonViewModel`) + Repository Pattern (`PokemonRepository`) como fuente única de verdad.
- **Reactividad:** `StateFlow` y corrutinas de Kotlin para estados de carga, búsqueda, filtros y sincronización.
- **Red e Imágenes:** Cliente REST con Retrofit + OkHttp Logging Interceptor (`PokeApiService`) y carga asíncrona con Coil Compose.
- **Persistencia Local:** `SharedPreferences` + Gson (`PokemonCacheManager`) con respaldo precargado que coloca a **#094 Gengar** al inicio.

### Diagrama de Arquitectura

```text
[PokeAPI REST] ──(Retrofit/OkHttp)──┐
                                    ├──> [PokemonRepository] ──(StateFlow)──> [PokemonViewModel] <──(Eventos)── [PokedexHomeScreen]
[PokemonCacheManager] ──(JSON/Prefs)┘


+-------------------------------------------------------+
| [O] PokéDex M3                     [Grid/List] [<3]   |
+-------------------------------------------------------+
| [Cloud] Servidor en Vivo / Caché Local       [Sync]   |
+-------------------------------------------------------+
| [Q] Buscar por nombre o #ID...                 [X]    |
+-------------------------------------------------------+
| [v] Filtrar Tipo (Spinner M3: Todos/Ghost/Poison/...) |
+-------------------------------------------------------+
| (X) Todas  ( ) Kanto  ( ) Johto  ( ) Hoenn            |
+-------------------------------------------------------+
| #094 Gengar [<3]  |  #001 Bulbasaur [<3]              |
| [Ghost] [Poison]  |  [Grass] [Poison]                 |
+-------------------------------------------------------+

+-----------------------------------+
| #094                 [<3]  [ X ]  |
|        ( GENGAR ARTWORK )         |
|              Gengar               |
|         [Ghost] [Poison]          |
| Peso: 40.5 kg | Altura: 1.5 m     |
| Región: Kanto                     |
| HP 60 | Atk 65 | Def 60 | SpA 130 |
+-----------------------------------+



📐 3. Esquemas Estructurales (Wireframes)
TopAppBar: Título centrado, botón para alternar entre LazyVerticalGrid (2 columnas) y LazyColumn, y filtro de favoritos.

Header de Caché: Tarjeta tonal con estado de conexión, timestamp de última sincronización y botón de recarga.

Controles de Filtro: OutlinedTextField reactivo, ExposedDropdownMenuBox (Spinner M3) y LazyRow con FilterChip.

Detalle: ModalBottomSheet con PokemonTypeBadge y barras de estadísticas animadas.

🎨 4. Maquetado Visual (Mockups)
Material 3 / Material You: Soporte para colores dinámicos en Android 12+ con respaldo Material 3, bordes redondeados de 16.dp a 24.dp y elevación tonal de 2.dp a 6.dp.

Paleta por tipo:

Fuego: #FFFF5722

Agua: #FF2196F3

Planta: #FF4CAF50

Eléctrico: #FFFFEB3B

Psíquico: #FFE91E63

Veneno: #FF9C27B0

Fantasma (Ghost): #FF7B1FA2

🚀 5. Propuestas de Mejora Implementadas
Interfaz (UI/UX): Alternancia dinámica entre cuadrícula y lista, insignias por tipo (PokemonTypeBadge) y ficha de detalle con barras animadas.

Filtrado y Spinner: Llenado dinámico de tipos a partir de los datos cargados, búsqueda por nombre o #ID (incluyendo 094), filtro por región y botón de limpiar filtros.

Caché y Actualización: Lectura Cache-First con respaldo local que prioriza a #094 Gengar, registro de última sincronización y recarga manual con manejo de errores.


📸 6. Capturas de Implementación

<img width="864" height="1152" alt="image" src="https://github.com/user-attachments/assets/cf1cb1d6-88f3-4986-97a0-0c5e2078a0e9" />
<img width="864" height="1152" alt="image" src="https://github.com/user-attachments/assets/dc8d8e08-cca3-4636-a2f8-8e38173488a9" />
<img width="864" height="1152" alt="image" src="https://github.com/user-attachments/assets/c24b4807-b6c1-4afc-8c6f-e38b272b0fef" />



