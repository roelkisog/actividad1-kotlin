# Mi Aplicación Android

Esta es una aplicación Android nativa desarrollada con Kotlin que muestra una navegación básica entre tres pantallas y manejo de formularios.

## Características

- Pantalla principal con logo y navegación
- Pantalla de presentación con información personal
- Formulario de contacto con validaciones
- Diseño moderno usando ConstraintLayout
- Estilos y colores personalizados
- Navegación entre Activities usando Intents

## Requisitos

- Android Studio Arctic Fox o superior
- SDK mínimo: API 24 (Android 7.0)
- Kotlin 1.8.0 o superior

## Instalación

1. Clonar el repositorio
2. Abrir el proyecto en Android Studio
3. Sincronizar el proyecto con Gradle
4. Ejecutar la aplicación en un emulador o dispositivo físico

## Estructura del Proyecto

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/miapp/
│   │   │   ├── MainActivity.kt
│   │   │   ├── PresentationActivity.kt
│   │   │   └── FormActivity.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── activity_presentation.xml
│   │   │   │   └── activity_form.xml
│   │   │   ├── values/
│   │   │   │   ├── colors.xml
│   │   │   │   └── styles.xml
│   │   │   └── drawable/
│   │   │       └── ic_logo.xml
│   │   └── AndroidManifest.xml
└── build.gradle
```

## Validaciones Implementadas

1. Nombre:
   - Campo requerido
   - No puede estar vacío

2. Email:
   - Campo requerido
   - Debe tener formato válido de email
   - Se utiliza Patterns.EMAIL_ADDRESS para la validación

3. Mensaje:
   - Campo requerido
   - No puede estar vacío

## Capturas de Pantalla

[Aquí se incluirían las capturas de pantalla de cada Activity]

## Funcionalidades Adicionales

- Uso de ViewBinding para una referencia más segura a las vistas
- Implementación de Material Design Components
- Manejo de estados y validaciones en tiempo real
- Retroalimentación visual mediante Toast y TextView
