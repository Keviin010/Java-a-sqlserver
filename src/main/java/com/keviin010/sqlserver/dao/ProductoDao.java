package com.keviin010.sqlserver.dao;

import com.keviin010.sqlserver.model.Producto;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ProductoDao {
    Producto crear(Producto producto) throws SQLException;
    Optional<Producto> buscarPorId(int id) throws SQLException;
    List<Producto> listar() throws SQLException;
    boolean actualizar(Producto producto) throws SQLException;
    boolean eliminar(int id) throws SQLException;
}
