# 🧮 My Calculator

> Calculadora científica para Android desarrollada con **Kotlin** y **Jetpack Compose**, siguiendo el patrón de arquitectura **MVVM** organizado por módulos.

---

## 📱 Vista previa

| Portrait | Landscape | Científica |
|----------|-----------|------------|
| Teclado numérico estilo iOS | Layout adaptativo horizontal | Drawer con funciones avanzadas |

---

## ✨ Funcionalidades

- ➕ Operaciones básicas: suma, resta, multiplicación, división
- 🔢 Funciones científicas: sin, cos, tan, log, ln, √, x², x³, xʸ, eˣ, 1/x, x!
- 📐 Modo DEG / RAD para funciones trigonométricas
- 🔄 Constantes: π, e, Rand
- ⌫ Borrado carácter por carácter
- 📜 Historial de operaciones
- 🌗 Tema oscuro estilo iOS
- 📱 Layout adaptativo portrait / landscape
- 🔃 Estado persistente al rotar la pantalla (ViewModel)
- 🧭 Navegación con Jetpack Navigation Compose

---

## 🏗️ Arquitectura

El proyecto implementa **MVVM (Model - View - ViewModel)** organizado por **feature modules**:

```
my_calculator/
│
├── MainActivity.kt              → Punto de entrada
├── navigation/
│   └── AppNavigation.kt         → Orquestador de rutas
│
├── calculator/                  → Módulo principal
│   ├── CalculadoraEstado.kt     ← M  Datos puros
│   ├── CalculadoraLogic.kt      ← M  Reglas matemáticas
│   ├── CalculadoraViewModel.kt  ← VM Puente, sobrevive rotaciones
│   └── ui/                      ← V  Todo lo visual
│       ├── components/
│       │   ├── BotonCalc.kt
│       │   └── Extensions.kt
│       ├── sections/
│       │   ├── BarraSuperior.kt
│       │   ├── DisplaySection.kt
│       │   └── BotonesBasicos.kt
│       └── screens/
│           ├── CalculadoraScreen.kt
│           └── DrawerCientifico.kt
│
├── historial/                   → Módulo historial (solo vista)
│   └── ui/
│       └── HistorialScreen.kt
│
└── theme/                       → Estilos compartidos
    ├── Colors.kt
    └── Theme.kt
```

### Flujo de datos

```
Usuario pulsa botón
        ↓
View llama viewModel.onAccion()
        ↓
ViewModel llama procesarAccion()
        ↓
Logic devuelve nuevo CalculadoraEstado
        ↓
ViewModel actualiza estado
        ↓
Compose redibuja la UI
```

---

## 🛠️ Tecnologías

| Tecnología | Uso |
|------------|-----|
| Kotlin | Lenguaje principal |
| Jetpack Compose | UI declarativa |
| ViewModel | Gestión de estado |
| Navigation Compose | Navegación entre pantallas |
| Material 3 | Sistema de diseño |
| Kotlin Math | Funciones matemáticas |

---

## 📦 Dependencias principales

```gradle
implementation "androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0"
implementation "androidx.navigation:navigation-compose:2.7.0"
implementation "androidx.activity:activity-compose"
implementation "androidx.compose.material3:material3"
```

---

## 🚀 Cómo ejecutar

1. Clona el repositorio:
```bash
git clone https://github.com/DavidMG2002/My_Calculator.git
```

2. Abre el proyecto en **Android Studio**

3. Sincroniza el Gradle con **Sync Now**

4. Ejecuta en un emulador o dispositivo físico con **Android API 26+**

---

## 📐 Patrones y decisiones de diseño

- **Inmutabilidad**: el estado nunca se modifica directamente, siempre se usa `.copy()`
- **Funciones puras**: `CalculadoraLogic` no tiene efectos secundarios ni dependencias de Android
- **Flujo unidireccional**: la View nunca modifica el estado directamente
- **Feature modules**: cada módulo es autónomo y tiene sus propias capas
- **Layout adaptativo**: detecta orientación y cambia entre portrait y landscape automáticamente

---

## 👨‍💻 Autor

**David MG** — [@DavidMG2002](https://github.com/DavidMG2002)

---

<p align="center">Desarrollado con ❤️ en Kotlin + Jetpack Compose</p>
