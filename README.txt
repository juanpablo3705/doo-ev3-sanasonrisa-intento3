Proyecto Maven - Clínica Dental SonrisaSana (EV3 - MySQL JDBC)

Requisitos:
- JDK 21
- MySQL activo en localhost:3306 (usuario: root, clave vacía en ConexionSQL.java)

Pasos para ejecutar:
1. Ejecutar el script SQL ubicado en: database/clinica_dental_fx.sql
   (crea la base de datos clinica_dental_fx, las tablas ortodoncia e implante, y 4 registros de prueba).
2. Abrir el proyecto en IntelliJ IDEA, recargar Maven y ejecutar cl.duoc.clinica.Launcher.
   También se puede ejecutar desde consola con: mvn clean javafx:run
