# ZeroPuff 🚭

Aplicación Android para ayudar a reducir y dejar el consumo de vapeadores.

Desarrollada como proyecto final del CFGS en Desarrollo de Aplicaciones Multiplataforma (DAM).

## ¿Qué problema resuelve?

Las apps existentes para dejar de fumar están diseñadas para tabaco tradicional 
y no contemplan el seguimiento específico del vapeo. ZeroPuff permite registrar 
el consumo en puffs, los momentos de antojo y ver estadísticas de progreso, 
todo orientado al usuario que quiere reducir o dejar el vapeador.

## Funcionalidades

- Registro e inicio de sesión
- Crear y gestionar intentos de dejar el vapeo
- Registrar consumo diario (slider de puffs + gasto)
- Registrar momentos de antojo con intensidad y texto libre
- Estadísticas filtradas por semana, mes o total
- Sistema de logros desbloqueables
- Funciona 100% offline

## Tecnologías

- **Kotlin** — lenguaje oficial Android
- **Android Studio** — IDE y emulador
- **SQLite** — base de datos local con 5 tablas
- **XML** — diseño de interfaces

## Arquitectura

Base de datos con 5 entidades: Usuario → Intento → Consumo / Antojo / Logro

## Autor

Carolina del Arco — [github.com/carolinadelarco](https://github.com/carolinadelarco)
