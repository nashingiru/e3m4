# LibroFacil - Aplicación de Préstamo de Libros

Aplicación Android nativa para gestión de préstamos de libros en bibliotecas comunitarias. Desarrollada en Java con arquitectura basada en Fragments y Navigation Component.

## Características

- Cuatro pantallas principales gestionadas mediante Fragments
- Navegación intuitiva con BottomNavigationView
- Catálogo de libros con RecyclerView y MaterialCardView
- Gestión de préstamos activos e historial
- Diseño responsive siguiendo Material Design 3
- Búsqueda rápida de libros desde pantalla de inicio
- Filtros por género mediante ChipGroup
- Estado visual de disponibilidad de libros

## Requisitos Técnicos

- Android Studio Otter 3 Feature Drop | 2025.2.3
- JDK 17
- SDK mínimo: API 27 (Android 8.1)
- SDK target: API 36 (Android 14)
- Lenguaje: Java 8

## Estructura del Proyecto

```
app/
├── src/main/java/com/librofacil/app/
│   ├── ui/
│   │   ├── HomeFragment.java
│   │   ├── CatalogoFragment.java
│   │   ├── PrestamosFragment.java
│   │   └── PerfilFragment.java
│   ├── adapter/
│   │   └── LibroAdapter.java
│   ├── model/
│   │   └── Libro.java
│   └── MainActivity.java
├── src/main/res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   ├── fragment_home.xml
│   │   ├── fragment_catalogo.xml
│   │   ├── fragment_prestamos.xml
│   │   ├── fragment_perfil.xml
│   │   └── item_libro.xml
│   ├── navigation/
│   │   └── nav_graph.xml
│   ├── menu/
│   │   └── bottom_nav_menu.xml
│   ├── drawable/
│   │   ├── ic_home.xml
│   │   ├── ic_book.xml
│   │   ├── ic_history.xml
│   │   └── ic_person.xml
│   └── values/
│       ├── colors.xml
│       ├── themes.xml
│       └── strings.xml
```

## Configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/nashingiru/e3m4.git
```

### 2. Abrir el proyecto en Android Studio

- File > Open > Selecciona la carpeta del proyecto
- Espera a que Android Studio sincronice las dependencias de Gradle

### 3. Ejecutar en emulador o dispositivo

- Conecta dispositivo USB o inicia emulador
- Click en el botón Run (▶) en Android Studio

## Flujo de Navegación

La aplicación utiliza Navigation Component con BottomNavigationView para una navegación fluida entre pantallas:

### Inicio (HomeFragment)

Pantalla de bienvenida con búsqueda rápida y libros destacados en vista horizontal. Permite al usuario buscar libros por título, autor o género.

### Catálogo (CatalogoFragment)

Lista completa de libros disponibles con filtros por género mediante ChipGroup. Cada libro muestra:
- Título y autor
- Estado de disponibilidad (Disponible/No disponible)
- Botón para solicitar préstamo

### Préstamos (PrestamosFragment)

Gestión de préstamos activos e historial con pestañas TabLayout. Muestra los libros actualmente prestados con opción de devolución.

### Perfil (PerfilFragment)

Información del usuario, estadísticas de uso (préstamos totales, activos, puntualidad) y opción de cerrar sesión.

La navegación es stateful: cada fragment mantiene su estado al cambiar entre pantallas sin necesidad de recrear vistas.

## Assets y Recursos

### Paleta de Colores

- Primario: #673AB7 (Púrpura biblioteca)
- Primario oscuro: #512DA8
- Secundario: #03DAC5 (Teal)
- Éxito: #4CAF50 (Verde para estado "disponible")

### Componentes UI Implementados

- AppBarLayout + MaterialToolbar
- BottomNavigationView con 4 items
- RecyclerView con LinearLayoutManager (vertical y horizontal)
- MaterialCardView para tarjetas de libros
- ChipGroup para filtros de género
- TabLayout para cambiar entre préstamos activos/historial
- ConstraintLayout como layout principal
- ScrollView en fragmento de perfil

### Íconos

Todos los íconos son vectoriales (SVG convertidos a XML) tomados de Material Icons:

- ic_home.xml - Icono de inicio
- ic_book.xml - Icono de catálogo/libros
- ic_history.xml - Icono de historial/préstamos
- ic_person.xml - Icono de perfil de usuario

## Control de Versiones

El proyecto sigue un flujo de trabajo Git con commits atómicos y descriptivos:

```bash
# Secuencia de commits principales
1. feat: estructura inicial del proyecto LibroFacil
2. build: configuración Gradle con Navigation Component y Material Design
3. style: paleta de colores y assets visuales
4. feat: navigation graph con 4 fragments definidos
5. ui: layouts XML para MainActivity y fragments
6. model: clase Libro con atributos básicos
7. feat: adaptador LibroAdapter para RecyclerView
8. feat: implementación HomeFragment y CatalogoFragment en Java
9. feat: implementación PrestamosFragment y PerfilFragment en Java
10. feat: MainActivity con Navigation Component
11. fix: ajuste targetSdk a 36 para compatibilidad con Android Studio
12. docs: README y ajustes finales
```

Rama principal: `main`

## Generación del APK

### 1. En Android Studio

Build > Build Bundle(s) / APK(s) > Build APK(s)

### 2. Ubicación del APK generado

```
app/build/outputs/apk/debug/app-debug.apk
```

### 3. Verificación

- El APK pesa aproximadamente 3-5 MB
- Se instala correctamente en dispositivos Android 8.1+
- La aplicación inicia sin errores y muestra todas las 4 pantallas

## Capturas de Pantalla

### HomeFragment
Pantalla de inicio con libros destacados en vista horizontal y barra de búsqueda.

### CatalogoFragment
Catálogo completo con lista de libros, estado de disponibilidad y botones de solicitud.

### PrestamosFragment
Préstamos activos con opción de devolución y pestañas para historial.

### PerfilFragment
Información del usuario con estadísticas y botón de cerrar sesión.

## Decisiones de Diseño

### Fragments vs Activities

Se eligieron Fragments por su eficiencia en memoria y capacidad para navegación tabbed sin recrear actividades completas. Los Fragments permiten mantener el estado de cada pantalla al navegar entre ellas.

### Navigation Component

Permite gestión centralizada de navegación, retroceso automático y deep linking sin código boilerplate. La navegación se define en un archivo XML (nav_graph.xml) lo que facilita la visualización y mantenimiento del flujo de la aplicación.

### Material Design 3

Proporciona consistencia visual, accesibilidad y experiencia de usuario familiar para usuarios Android. La paleta de colores púrpura está asociada tradicionalmente con bibliotecas y educación.

### RecyclerView sobre ListView

Mayor eficiencia en renderizado de listas largas y mejor soporte para animaciones y vistas complejas. El RecyclerView recicla vistas que salen de pantalla, optimizando el uso de memoria.

### ViewBinding

Elimina findViewById() manual, reduce errores de casting y mejora el rendimiento en tiempo de compilación. Proporciona acceso directo a las vistas mediante propiedades generadas automáticamente.

