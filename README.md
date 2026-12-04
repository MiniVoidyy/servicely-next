# ServiceLy Next

Advanced service management app for Android with Material 3 Expressive design.

## Features

- **Service Management**: Start, stop, freeze, unfreeze, disable, enable services
- **App Hibernation**: Hibernate apps to save battery and resources
- **Auto Rules**: Create automation rules with triggers (screen off, charging, battery low, time-based, app launch) and actions
- **Battery Optimization**: Monitor and control battery drain per app
- **Material 3 Expressive**: Modern UI with dynamic color theming
- **Dark Theme**: Full dark mode support
- **Hilt DI**: Dependency injection architecture
- **Jetpack Compose**: Modern declarative UI

## Project Structure

```
service-ly-next/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/servicelynext/
│       │   ├── ServiceLyApplication.kt
│       │   ├── data/
│       │   │   ├── ServiceMonitorService.kt
│       │   │   ├── AppHibernationService.kt
│       │   │   └── BootReceiver.kt
│       │   ├── domain/
│       │   │   ├── Models.kt
│       │   │   └── ServiceRepository.kt
│       │   └── ui/
│       │       ├── main/
│       │       │   ├── MainActivity.kt
│       │       │   └── MainViewModel.kt
│       │       ├── apps/AppsScreen.kt
│       │       ├── rules/RulesScreen.kt
│       │       ├── services/ServicesScreen.kt
│       │       ├── settings/SettingsScreen.kt
│       │       └── theme/
│       │           ├── Theme.kt
│       │           └── Type.kt
│       └── res/
│           ├── drawable/
│           │   ├── ic_servicely_logo.xml
│           │   ├── ic_launcher_background.xml
│           │   └── ic_launcher_foreground.xml
│           ├── mipmap-*/
│           │   ├── ic_launcher.xml
│           │   └── ic_launcher_round.xml
│           ├── values/
│           │   ├── colors.xml
│           │   ├── strings.xml
│           │   └── themes.xml
│           ├── values-night/
│           │   └── themes.xml
│           └── xml/
│               └── data_extraction_rules.xml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── gradle/wrapper/
    └── gradle-wrapper.properties
```

## Requirements

- Android Studio (latest)
- Android SDK 34
- Kotlin 1.9+
- Jetpack Compose
- Hilt for dependency injection

## Permissions

- `FOREGROUND_SERVICE` - For background monitoring
- `RECEIVE_BOOT_COMPLETED` - Start on boot
- `WRITE_SETTINGS` - System settings access
- `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` - Battery optimization control
- `ACCESS_NETWORK_STATE` - Network monitoring
- `INTERNET` - Network access

## Roadmap

- [x] Material 3 Expressive UI
- [x] Service management CRUD
- [x] App hibernation
- [x] Auto rules engine
- [x] Hilt DI
- [ ] Root access integration
- [ ] Accessibility service integration
- [ ] Widget support
- [ ] Quick settings tiles
- [ ] Backup/restore
- [ ] Export/import rules
- [ ] Log viewer
- [ ] Battery stats dashboard
