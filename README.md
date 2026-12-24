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
