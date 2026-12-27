package com.keviin010.sqlserver.dao;

import com.keviin010.sqlserver.config.DatabaseConfig;
import com.keviin010.sqlserver.model.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Cada operación abre y cierra su propia conexión. */
public class ProductoDaoImpl implements ProductoDao {
    @Override
    public Producto crear(Producto producto) throws SQLException {
        String sql = "INSERT INTO dbo.productos (nombre, precio, stock) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bind(statement, producto);
            if (statement.executeUpdate() != 1) {
                throw new SQLException("No se pudo crear el producto");
            }
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("No se recibió el identificador generado");
                }
                producto.setId(keys.getInt(1));
            }
            return producto;
        }
    }

    @Override
    public Optional<Producto> buscarPorId(int id) throws SQLException {
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT id, nombre, precio, stock FROM dbo.productos WHERE id = ?")) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(map(result)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Producto> listar() throws SQLException {
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT id, nombre, precio, stock FROM dbo.productos ORDER BY id");
             ResultSet result = statement.executeQuery()) {
            List<Producto> productos = new ArrayList<>();
            while (result.next()) {
                productos.add(map(result));
            }
            return productos;
        }
    }

    @Override
    public boolean actualizar(Producto producto) throws SQLException {
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "UPDATE dbo.productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?")) {
            bind(statement, producto);
            statement.setInt(4, producto.getId());
            return statement.executeUpdate() == 1;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM dbo.productos WHERE id = ?")) {
            statement.setInt(1, id);
            return statement.executeUpdate() == 1;
        }
    }

    private static void bind(PreparedStatement statement, Producto producto) throws SQLException {
        statement.setNString(1, producto.getNombre());
        statement.setBigDecimal(2, producto.getPrecio());
        statement.setInt(3, producto.getStock());
    }

    private static Producto map(ResultSet result) throws SQLException {
        return new Producto(result.getInt("id"), result.getNString("nombre"),
                result.getBigDecimal("precio"), result.getInt("stock"));
    }
}
