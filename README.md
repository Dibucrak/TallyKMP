# TallyKMP — Goal Counter Multiplatform App (Android & iOS)

Aplicación móvil de contadores con metas hecha con **Kotlin Multiplatform** y **Compose Multiplatform** para **Android** e **iOS**, basada en el sistema de diseño **TallyKMP** de Stitch.

## Pantallas implementadas

1. **Lista de Contadores** (`CounterListScreen.kt`): resumen de contadores activos y metas alcanzadas, filtros (`Todos`, `En curso`, `Completados`), incremento rápido `+1`/`+step` por tarjeta, barra de progreso animada y navegación inferior.
2. **Contador Activo** (`ActiveCounterScreen.kt`): lectura numérica gigante en `Fira Code` con dígitos tabulares, pill de estado (`Faltan X` / `¡Meta alcanzada!` / `¡Meta superada!`), botón ergonómico `+1`, controles `Restar` y `Reiniciar`, modal para editar título/meta/incremento y selector rápido de contadores (`Tus contadores`).
3. **Nuevo Contador** (`CreateCounterScreen.kt`): formulario de título, meta objetivo con sugerencias rápidas (`10`, `25`, `50`, `100`) y selector de incremento por toque (`+1`, `+5`, `+10`).
4. **Ajustes** (`SettingsScreen.kt`): selector de apariencia (`Claro`, `Oscuro`, `Sistema`) y preferencias de vibración háptica (`Vibración háptica` y `Aviso al cumplir meta`).

## Características multiplataforma

- **UI 100% compartida** en `composeApp/src/commonMain` con los tokens de color claro/oscuro, formas y tipografías (`Rubik`, `Plus Jakarta Sans`, `Fira Code`) de `DESIGN.md`.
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
