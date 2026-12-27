# Changelog

Los cambios relevantes se documentan aquí. Se utiliza versionado semántico con tags `vMAJOR.MINOR.PATCH`.

## [0.1.0] - 2026-12-27

### Añadido
- Proyecto Maven para Java 17 y controlador JDBC de Microsoft SQL Server.
- Modelo Producto y CRUD JDBC mediante interfaz DAO, PreparedStatement y try-with-resources.
- Conexión configurable mediante DB_URL, DB_USER y DB_PASSWORD, sin credenciales en el código.
- Aplicación de demostración y esquema SQL para la tabla productos.
- Pruebas unitarias JUnit 5 del modelo e integración continua con GitHub Actions.
- Documentación de instalación, configuración, ramas y versiones; licencia MIT.

### Estado
- Primera versión preliminar; las pruebas unitarias no requieren SQL Server.
- La conectividad y las operaciones contra una instancia real requieren configuración y validación en el entorno de destino.
