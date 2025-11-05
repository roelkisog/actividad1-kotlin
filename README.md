# Mi Aplicación KMM (Kotlin Multiplatform Mobile)

Esta es una aplicación multiplataforma desarrollada con Kotlin Multiplatform Mobile que funciona tanto en Android como en iOS.

## Características

- Código compartido entre Android e iOS
- Interfaces nativas para cada plataforma
- Validaciones de formulario compartidas
- Modelo de datos común

## Estructura del Proyecto

```
MiAppKMM/
├── shared/                 # Módulo compartido entre Android e iOS
│   ├── src/
│   │   ├── commonMain/    # Código común para ambas plataformas
│   │   │   ├── model/     # Modelos de datos
│   │   │   └── validation/# Lógica de validación
│   │   ├── androidMain/   # Código específico para Android
│   │   └── iosMain/       # Código específico para iOS
│   └── build.gradle.kts   # Configuración del módulo compartido
├── androidApp/            # Aplicación Android
│   ├── src/
│   │   └── main/
│   │       ├── java/     # Código específico de Android
│   │       └── res/      # Recursos de Android
│   └── build.gradle.kts
├── iosApp/               # Aplicación iOS
│   ├── iosApp/
│   │   ├── ContentView.swift
│   │   └── iOSApp.swift
│   └── iosApp.xcodeproj
└── build.gradle.kts      # Configuración principal del proyecto
```

## Requisitos

### Android
- Android Studio Arctic Fox o superior
- SDK mínimo: API 24 (Android 7.0)
- Kotlin 1.8.0 o superior

### iOS
- Xcode 13 o superior
- iOS 14 o superior
- macOS para desarrollo iOS

## Instalación

### Android
1. Abrir el proyecto en Android Studio
2. Sincronizar el proyecto con Gradle
3. Ejecutar la aplicación en un emulador o dispositivo Android

### iOS
1. Abrir iosApp/iosApp.xcodeproj en Xcode
2. Seleccionar un simulador o dispositivo iOS
3. Ejecutar la aplicación

## Código Compartido

El módulo 'shared' contiene:
- Modelos de datos (UserInfo, ContactForm)
- Lógica de validación de formularios
- Utilidades comunes

## Próximos Pasos

Para completar la aplicación:
1. Implementar las interfaces de usuario nativas en Android
2. Implementar las interfaces de usuario nativas en iOS
3. Conectar las interfaces con el código compartido
4. Agregar tests unitarios en el módulo compartido
