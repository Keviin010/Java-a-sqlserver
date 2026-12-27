-- Ejecutar en la base de datos de destino antes de usar la aplicación.
CREATE TABLE dbo.productos (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nombre NVARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);
