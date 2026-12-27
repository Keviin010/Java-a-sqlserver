# java-sqlserver-crud

Aplicación de consola en Java para gestionar productos en Microsoft SQL Server mediante JDBC y el patrón DAO. Incluye un CRUD de `Producto`, una demostración explícita y pruebas unitarias del modelo.

## Tecnologías

- **Java 17**.
- **Maven** para dependencias, compilación y pruebas.
- Driver de Microsoft SQL Server **mssql-jdbc 12.8.1.jre11**.
- **JUnit 5** (JUnit Jupiter 5.11.4).
- **SQL Server** como base de datos.

## Funcionalidades

El CRUD de `Producto` permite:
- Crear un producto y recuperar su identificador generado.
- Buscar por identificador y listar los productos ordenados por identificador.
- Actualizar nombre, precio y stock.
- Eliminar por identificador.

La implementación `ProductoDaoImpl` utiliza consultas parametrizadas con `PreparedStatement` y cierra conexiones y recursos con `try-with-resources`. Cada operación abre su propia conexión. El modelo contiene `id`, `nombre`, `precio` y `stock`.

## Estructura del proyecto

```text
.
├── .github/workflows/ci.yml       # CI: Java 17 y mvn -B verify
├── sql/schema.sql                # Creación de dbo.productos
├── src/
│   ├── main/java/com/keviin010/sqlserver/
│   │   ├── App.java              # Demostración con --demo
│   │   ├── config/DatabaseConfig.java
│   │   ├── dao/ProductoDao.java
│   │   ├── dao/ProductoDaoImpl.java
│   │   └── model/Producto.java
│   └── test/java/com/keviin010/sqlserver/model/
│       └── ProductoTest.java
├── .gitignore
├── CHANGELOG.md
├── LICENSE
├── pom.xml
└── README.md
```

## Requisitos

- JDK 17 y Maven disponibles en la terminal.
- Acceso a los repositorios de dependencias de Maven para la primera compilación.
- Para ejecutar el CRUD: una instancia accesible de SQL Server, una base de datos de destino y un usuario con permisos adecuados sobre `dbo.productos`.
- Un cliente SQL, como SQL Server Management Studio o `sqlcmd`, para ejecutar el esquema.

Las pruebas unitarias actuales comprueban el modelo y **no requieren SQL Server**. No son pruebas de integración del DAO ni validan la conectividad real.

## Configuración de la base de datos

`DatabaseConfig` lee exclusivamente estas variables de entorno; las tres son obligatorias y no pueden estar vacías:

| Variable | Contenido |
| --- | --- |
| `DB_URL` | URL de conexión JDBC de tu instancia y base de datos de SQL Server. |
| `DB_USER` | Usuario de la base de datos. |
| `DB_PASSWORD` | Contraseña del usuario. |

Ejemplo para una terminal Bash o Zsh:
```bash
export DB_URL='<tu-url-jdbc>'
export DB_USER='<usuario>'
export DB_PASSWORD='<contraseña>'
```

Sustituye los placeholders en tu entorno local por los valores de tu instalación. No guardes credenciales en el código ni las subas al repositorio. La aplicación no carga automáticamente archivos `.env`.

### Crear la tabla

Antes de ejecutar la demostración, abre [sql/schema.sql](sql/schema.sql) en tu cliente SQL y ejecútalo **en la base de datos de destino**. El script crea `dbo.productos` con un identificador autogenerado, nombre, precio y stock; no crea la base de datos.

Ejecuta el script una sola vez sobre una base donde la tabla todavía no exista: no contiene una comprobación de existencia.

## Compilar y probar

Desde la carpeta que contiene `pom.xml`:

```bash
mvn package
mvn test
```

`mvn package` compila, ejecuta las pruebas y genera el paquete en `target/`. `mvn test` permite ejecutar las pruebas por separado. El workflow de [GitHub Actions](.github/workflows/ci.yml) ejecuta `mvn -B verify` con Java 17 en los eventos `push` y `pull_request`.

## Ejecutar la demostración

Con la tabla creada y las variables de entorno configuradas:

```bash
mvn compile exec:java -Dexec.args="--demo"
```

> **Advertencia:** `--demo` modifica la base de datos configurada. Crea un producto de ejemplo, lo consulta, cambia su stock, lista productos e intenta eliminar el producto creado en un bloque `finally`. Úsalo solo en un entorno de desarrollo o pruebas, nunca con datos de producción. Un error de conexión u operación puede impedir que finalice la limpieza.

Sin el argumento `--demo`, `App` muestra las instrucciones de uso y termina sin ejecutar el CRUD.

## Flujo de ramas

- `main`: código estable.
- `develop`: integración de cambios antes de incorporarlos a la rama estable.
- `feature/*`: nuevas funcionalidades, desarrolladas a partir de `develop` y propuestas para su integración mediante pull request.

## Versionado

Se utiliza **versionado semántico** con el formato `MAJOR.MINOR.PATCH` y tags `vMAJOR.MINOR.PATCH`: cambios incompatibles, nuevas funcionalidades compatibles y correcciones, respectivamente. La versión declarada actualmente en `pom.xml` es `0.1.0`, una versión preliminar.

Consulta el historial en [CHANGELOG.md](CHANGELOG.md).

## Licencia y autor

Distribuido bajo la [licencia MIT](LICENSE).

**Kevin Royo** — GitHub: [Keviin010](https://github.com/Keviin010).
