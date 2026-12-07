# Proyecto poo
---
OPP University Project focused on exploratory data analysis powered by machine-learning algorithms and AI applied to real markets
![texto alternativo](https://b3666184.assetcdn.net/2.0/3666184/wp-content/uploads/2026/11/snow-leopard-paws-at-you-memes-2-20261102.jpg?lossy=2&strip=1&webp=1)

## Base de datos (login)

La app guarda usuarios y su historial de consultas en **MySQL** (conexion JDBC, como en la guia de clase).

1. Tener MySQL corriendo en `localhost:3306` (MySQL Server 8 o XAMPP).
2. Ejecutar una vez `database/esquema.sql` (MySQL Workbench, phpMyAdmin > SQL, o `mysql -u root -p < database/esquema.sql`). Crea la base `proyectopoo` con las tablas `usuarios` y `consultas`.
3. Si tu usuario `root` tiene contrasena, crear la variable de entorno de Windows `MYSQL_PASSWORD` con ese valor (con XAMPP no hace falta: la clave viene vacia). Reiniciar el IDE despues.
4. Para precios de acciones se necesita la variable `TWELVEDATA_API_KEY` (gratis en twelvedata.com), y para el asistente de IA la variable `GEMINI_API_KEY` (gratis en aistudio.google.com).

Para correr: `GUI/src/main/java/org/example/gui/Launcher.java`. Para probar solo la conexion: `logic/src/main/java/org/example/logic/bd/PruebaBD.java`.

## Diagrama de clases

Esta en `docs/diagrama-clases.drawio` (abrir con app.diagrams.net o la extension "Draw.io Integration" de VS Code). Tiene 3 paginas: productos e indicadores, base de datos y login, e interfaz grafica.
