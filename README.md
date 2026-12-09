![texto alternativo](https://b3666184.assetcdn.net/2.0/3666184/wp-content/uploads/2026/11/snow-leopard-paws-at-you-memes-2-20261102.jpg?lossy=2&strip=1&webp=1)

# Proyecto poo
---
OPP University Project focused on exploratory data analysis powered by machine-learning algorithms and AI applied to real markets
## Que hace la aplicacion

- **Login y registro** de usuarios guardados en MySQL. Las contrasenas se guardan como hash SHA-256, nunca en texto plano.
- **Grafica de precios** de acciones (ej. `AAPL`) y criptomonedas (ej. `BTC/USD`) con datos de Twelve Data, eligiendo fechas e intervalo.
- **Indicadores:** dibuja sobre la grafica una media movil (5) y una linea de tendencia (regresion lineal).
- **Mi historial:** cada busqueda se guarda en la base de datos y se puede consultar.
- **Own Analysis (archivos CSV):** cambia a una segunda pantalla. En **File > Open** se escoge un `.csv`, luego **Scatter** (puntos) o **Line** (linea), se elige la columna del eje X y la del eje Y, y **Visualize** dibuja la grafica. Al hacer clic en un punto se ven sus valores. Hay un archivo de ejemplo en `logic/src/main/java/org/example/logic/resources/ai_student_impact_dataset.csv`.
- **Asistente de IA** (Gemini) en el panel derecho.
- Mensajes de error en pantalla (ticker invalido o sin datos), boton **Cerrar sesion** y menu File > Open / Close y Help > About.

## Programacion orientada a objetos

| Concepto | Donde esta |
|---|---|
| **Herencia** | `Stock` y `Crypto` extends `Product` · `Usuario` y `Consulta` extends `Entidad` · `GraficoDispersion` y `GraficoLinea` extends `GraficoCSV` · `BotonPrincipal`, `BotonSecundario` y `BotonPeligro` extends `BotonApp` (que extends `Button` de JavaFX) · `CredencialesInvalidasException` extends `Exception` · `HelloApplication` extends `Application` |
| **Clases abstractas** | `Product` (`getTipo()`), `Entidad` (`describir()`), `GraficoCSV` (`getNombre()`), `BotonApp` (`getColor()`) |
| **Interfaces** | `Indicador` (implementada por `MediaMovil` y `Tendencia`) · `Repositorio<T>` (implementada por `UsuarioDAO` y `ConsultaDAO`) |
| **Polimorfismo** | `Product producto = new Crypto(...)` o `new Stock(...)` en `HelloController` · `GraficoCSV grafico = new GraficoDispersion()` o `new GraficoLinea()` segun el boton Scatter o Line · arreglo `Indicador[]` que dibuja cada indicador a su manera · `Repositorio<Usuario> r = new UsuarioDAO()` y `List<Entidad>` en `PruebaBD` |
| **Sobrecarga** | dos constructores en `Usuario` y en `Consulta` · `LectorCSV.leer(String)` y `LectorCSV.leer(File)` |
| **Encapsulamiento** | atributos `private`/`protected` con getters en las clases de `logic` |
| **Base de datos** | MySQL con JDBC: `Conexion`, `UsuarioDAO`, `ConsultaDAO` (paquete `logic/bd`) |
| **Interfaz grafica** | JavaFX con FXML: `login-view.fxml`, `hello-view.fxml`, `LoginController`, `HelloController` |

## Estructura del proyecto

- `logic/`: la logica. Productos (`Product`, `Stock`, `Crypto`), indicadores y lector de CSV (`analisis/`), base de datos y login (`bd/`) y el cliente del chat de IA (`Wrapper/Https`).
- `GUI/`: la interfaz grafica en JavaFX. Pantallas `.fxml`, controladores, botones (`botones/`) y graficas de CSV (`graficos/`).
- `demo/`: prototipos de prueba.
- `database/esquema.sql`: crea la base de datos y sus tablas.
- `docs/diagrama-clases.drawio`: diagrama de clases.

## Como correrlo

1. **JDK 26** y un IDE con Maven (IntelliJ o VS Code). Al abrir el proyecto, recargar Maven (en IntelliJ: **Load Maven Changes**). La primera vez necesita internet para descargar las librerias.
   - Si IntelliJ marca "Unresolved dependency": panel Maven → **Unlink Maven Projects** → clic derecho en el `pom.xml` de la raiz → **Add as Maven Project**.
2. **MySQL** corriendo en `localhost:3306` (MySQL Server 8 o XAMPP).
3. Ejecutar **una vez** `database/esquema.sql` (MySQL Workbench, phpMyAdmin > SQL, o `mysql -u root -p < database/esquema.sql`). Crea la base `proyectopoo` con las tablas `usuarios` y `consultas`. Cada persona tiene su propia base local, asi que hay que registrarse la primera vez.
4. **Variables de entorno** de Windows (despues de crearlas, reiniciar el IDE):

   | Variable | Para que | Obligatoria |
   |---|---|---|
   | `MYSQL_PASSWORD` | contrasena de `root` de tu MySQL | solo si tu `root` tiene contrasena (con XAMPP no hace falta) |
   | `TWELVEDATA_API_KEY` | precios de acciones y criptomonedas | si (gratis en twelvedata.com) |
   | `GEMINI_API_KEY` | asistente de IA | solo para el chat (gratis en aistudio.google.com) |

5. Correr `GUI/src/main/java/org/example/gui/Launcher.java`, registrarse e ingresar.
   Para probar solo la conexion a la base: `logic/src/main/java/org/example/logic/bd/PruebaBD.java`.

## Diagrama de clases

Esta en `docs/diagrama-clases.drawio` (abrir con app.diagrams.net o la extension "Draw.io Integration" de VS Code). Tiene 4 paginas: productos e indicadores, base de datos y login, interfaz grafica, y analisis de CSV.

## Librerias

Maven las descarga solas: `twelvedata-java` (precios), `json` (respuesta de Gemini), `mysql-connector-j` (base de datos), `opencsv` (lectura de archivos CSV) y JavaFX (interfaz).
