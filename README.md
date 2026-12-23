# TallyKMP — Goal Counter Multiplatform App (Android & iOS)

Aplicación móvil de contadores con metas hecha con **Kotlin Multiplatform** y **Compose Multiplatform** para **Android** e **iOS**, basada en el sistema de diseño **TallyKMP** de Stitch.

## Pantallas implementadas

1. **Lista de Contadores** (`CounterListScreen.kt`): resumen de contadores activos y metas alcanzadas, barra de estado **Gaming HUD** (`LVL · RACHA · XP`) cuando el modo Gaming está activo, filtros (`Todos`, `En curso`, `Completados`), incremento rápido `+1`/`+step` por tarjeta, barra de progreso animada y navegación inferior.
2. **Contador Activo** (`ActiveCounterScreen.kt`): cabecera `MISIÓN ACTIVA` + `COMBO / XP` en modo Gaming HUD, lectura numérica gigante con dígitos tabulares, pill de estado (`Faltan X` / `¡Meta alcanzada!` / `¡Meta superada!`), multiplicadores rápidos (`+2`, `+5`, `+10`), botón ergonómico `+1`, controles `Restar` y `Reiniciar`, modal para editar título/meta/incremento y selector rápido de contadores (`Tus contadores`).
3. **Nuevo Contador** (`CreateCounterScreen.kt`): cabecera `NUEVA MISIÓN · +50 XP` en modo Gaming HUD, formulario de título, meta objetivo con sugerencias rápidas (`10`, `25`, `50`, `100`) y selector de incremento por toque (`+1`, `+5`, `+10`).
4. **Ajustes** (`SettingsScreen.kt`): selector de **Estilo de interfaz** (`Clásico` y `Gaming HUD`), selector de **Modo de color** (`Claro`, `Oscuro`, `Sistema`) y preferencias de vibración háptica (`Vibración háptica` y `Aviso al cumplir meta`).

## Características multiplataforma

- **UI 100% compartida** en `composeApp/src/commonMain` con los dos sistemas de diseño de Stitch:
  - **Clásico**: Alabastro/Carmesí en claro, Navy/Cyan en oscuro (`Rubik`, `Plus Jakarta Sans`, `Fira Code`).
  - **Gaming HUD**: Azul táctico en claro, Obsidiana/Carmesí/Cyan en oscuro (`Chakra Petch`, `Plus Jakarta Sans`, `JetBrains Mono`) y radios angulares.
- **Persistencia local nativa** (`expect`/`actual`): `SharedPreferences` en Android y `NSUserDefaults` en iOS.
- **Respuesta háptica nativa** (`expect`/`actual`): `VibrationEffect` (con doble pulso al cumplir la meta) en Android y `UIImpactFeedbackGenerator` / `UINotificationFeedbackGenerator` en iOS.

## Cómo compilar y ejecutar

### Android
```bash
./gradlew :composeApp:assembleDebug
```
O abre la carpeta raíz en Android Studio / Fleet y ejecuta la configuración `composeApp`.

### iOS (macOS + Xcode)
Abre `iosApp/iosApp.xcodeproj` en Xcode y presiona **Run**, o compila desde terminal:
```bash
xcodebuild -project iosApp/iosApp.xcodeproj \
  -scheme iosApp \
  -sdk iphonesimulator \
  -destination 'generic/platform=iOS Simulator' \
  build
```

### Tests compartidos
```bash
./gradlew :composeApp:testDebugUnitTest
```
