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

## Requisitos previos
- JDK 17 y Maven
- MySQL Workbench
- Acceso a la instancia RDS (Security Group con tu IP en el puerto 3306)

## Estructura del proyecto
```
src/main/java/vallegrande/edu/pe/demo/
├── controller/   Controladores y reporte
├── model/        Entidades, DAO y conexión
├── view/         Carga de vistas
└── HelloApplication, Launcher
src/main/resources/   Vistas FXML y reporte .jrxml
```

## Base de datos
Base `techfix` con tres tablas: `tipo_dispositivo` y `tecnico` (maestras) y `reparacion` (transaccional), con llaves foráneas, UNIQUE en el DNI y CHECK en DNI, estado y costo.

## Configuración
Las credenciales no se suben al repositorio. Crea un archivo `config.properties` en la raíz del proyecto con tus datos:

```
db.url=jdbc:mysql://TU-ENDPOINT-RDS:3306/techfix?serverTimezone=America/Lima&allowPublicKeyRetrieval=true
db.user=TU_USUARIO
db.password=TU_PASSWORD
```

## Ejecución
1. Ejecutar el script SQL de la base de datos en MySQL Workbench.
2. Crear `config.properties` con los datos de tu RDS.
3. Ejecutar la clase `Launcher`.

## Autor
Diego Alonso Melchor Quinto, Hackathon 261-S2, Valle Grande
