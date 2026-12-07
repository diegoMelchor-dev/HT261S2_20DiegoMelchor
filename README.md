# HT261S2_20DiegoMelchor

Sistema de gestión de reparaciones de dispositivos tecnológicos para **TechFix Solutions**. Aplicación de escritorio en JavaFX conectada a MySQL en AWS RDS.

## Funcionalidades
- Menú principal con acceso a la gestión de reparaciones y al reporte.
- CRUD de reparaciones: registrar, listar, actualizar y eliminar (eliminado lógico).
- Validaciones: DNI de 8 dígitos y único, campos obligatorios y costo numérico.
- Reporte de reparaciones con JasperReports.

## Tecnologías
- Java 17 y JavaFX 17
- Maven
- MySQL 8 en AWS RDS (conector mysql-connector-j)
- JasperReports
- IntelliJ IDEA y Scene Builder
- Figma (prototipo) y Git/GitHub

## Estructura del proyecto
src/main/java/vallegrande/edu/pe/demo/
├── controller/ Controladores y reporte
├── model/ Entidades, DAO y conexión
├── view/ Carga de vistas
└── HelloApplication, Launcher
src/main/resources/ Vistas FXML y reporte .jrxml


## Base de datos
Base `techfix` con tres tablas: `tipo_dispositivo` y `tecnico` (maestras) y `reparacion` (transaccional), con llaves foráneas, UNIQUE en el DNI y CHECK en DNI, estado y costo.

## Configuración
Las credenciales no se suben al repositorio. Crea un archivo `config.properties` en la raíz del proyecto:

db.url=jdbc:mysql://hackathon.c1acu4scgcl9.us-east-1.rds.amazonaws.com:3306/techfix?serverTimezone=America/Lima&allowPublicKeyRetrieval=true
db.user=admin
db.password=adminprueba10

## Ejecución
1. Ejecutar el script SQL de la base de datos en MySQL Workbench.
2. Crear `config.properties` con los datos de tu RDS.
3. Ejecutar la clase `Launcher`.
