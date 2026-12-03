# servicely-next

A modern, feature-rich fork of Franco's **Servicely** — a root service & wakelock manager for Android — rebuilt with **Material 3 Expressive**, **Jetpack Compose**, and a tunable service-management core.

> ⚠️ Requires root access. Service toggling and wakelock release need a rooted device with a working `su` binary.

## Core purpose (kept from original Servicely)
- **Service management** — list installed packages, toggle enable/disable via `pm`
- **Wakelock management** — view and release CPU wakelocks
- **Root check** — verify `su` access on launch

## Next-generation additions (service/wakelock focused)
- **Material 3 Expressive theme** — dynamic wallpaper color, expressive typography, light/dark/system modes
- **Service search & filter** — search by name/package, filter by category (system/network/location/sensor/account/other)
- **Service groups** — create groups of services and bulk enable/disable with one tap
- **Wakelock auto-release** — auto-release wakelocks on boot (toggle in settings)
- **Category chips** — quickly filter services by type
- **Service details screen** — per-app detail view (extensible)
- **Settings** — theme mode, dynamic color, show system services, auto-disable on boot, auto-release wakelocks, show category chips
- **Bottom navigation** — Dashboard, Services, Wakelocks, Groups, Settings
- **Deep links** — `servicely-next://services`, `servicely-next://wakelocks`, `servicely-next://settings`, etc.

## Tech stack
- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3 Expressive
- **Navigation:** Navigation Compose + Hilt Navigation
- **DI:** Hilt
- **Async:** Coroutines + Flow
- **Data:** DataStore Preferences, Shell-based root commands
- **Architecture:** Repository + UseCase + ViewModel (MVVM)
- **Min SDK:** 21 (Android 5+) | **Target SDK:** 35

## Project structure
```
servicely-next/
├── app/src/main/java/com/servicelynext/
│   ├── di/                # Hilt modules
│   ├── data/              # Repositories, preferences, shell datasource, models
│   ├── domain/            # Use cases
│   └── ui/                # Compose screens, theme, components, viewmodels, routes
├── app/src/main/res/      # Values, themes, drawables, xml
├── app/build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/libs.versions.toml
```

## Setup
1. Open the folder in **Android Studio** (Ladybug+ / Hedgehog).
2. Sync the Gradle project.
3. Run on a rooted device/emulator (API 21+).

## Root note
This app executes shell commands as root. Grant root when prompted by Magisk/APatch/KernelSU. The app checks for root on launch and shows a root setup screen if unavailable.

## CI
GitHub Actions (`.github/workflows/build.yml`) builds the debug APK on every push/PR to `main`/`master` and uploads it as an artifact.

## License
MIT. Inspired by [franciscofranco's Servicely](https://github.com/franciscofranco). This is an independent re-implementation ("next"), not the original binary.
