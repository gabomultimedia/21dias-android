# 21 Días — App Android

App nativa Android para **21 Días de Impulso Sostenible** — desarrollada en Kotlin + Jetpack Compose.

## Requisitos
- Min SDK: 26 (Android 8.0)
- Target SDK: 34 (Android 14)
- Kotlin 1.9+

## Stack
- **UI Framework:** Jetpack Compose
- **Architecture:** MVVM + Clean Architecture
- **Networking:** Retrofit + OkHttp
- **DI:** Hilt
- **Local Storage:** DataStore

## Features
- Login/Registro con JWT
- Dashboard con streak y progreso
- Vista de lecciones diarias
- Gamificación completa (XP, badges, rachas)
- Herramientas interactivas (Rueda de la Vida, Eisenhower, SMARTER)
- Diario personal
- Sistema de referidos
- Rankings / Leaderboard
- Community
- Premium upsell

## Setup

```bash
# Build debug
./gradlew assembleDebug

# Build release
./gradlew assembleRelease

# Clean
./gradlew clean
```

## APK Location
`app/build/outputs/apk/debug/app-debug.apk`

## Configuración

El API base está en: `https://api.21dias.app`

Ver documentación completa en: https://github.com/gabomultimedia/21dias-backend

## Google Play

Para subir a Google Play Beta:
1. Generar AAB signed: `./gradlew bundleRelease`
2. Firmar con keystore de producción
3. Subir a Google Play Console

## Assets

El equipo de diseño debe entregar:
- App icons (512x512 Play Store + mipmap)
- Badge icons (256x256, 16 badges)
- Streak flame animations (Lottie)
- Transformation cards para sharing

Ver `ASSETS_LIST.md` en el proyecto principal para lista completa.

## Repositorios Relacionados

- [21dias-backend](https://github.com/gabomultimedia/21dias-backend) — Backend API
- [21dias-ios](https://github.com/gabomultimedia/21dias-ios) — App iOS

## Licencia
Proprietario — Gabriel Medina Meneses / QRETARIA Marketing
