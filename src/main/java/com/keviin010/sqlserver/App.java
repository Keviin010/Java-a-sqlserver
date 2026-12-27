package com.keviin010.sqlserver;

import com.keviin010.sqlserver.dao.ProductoDao;
import com.keviin010.sqlserver.dao.ProductoDaoImpl;
import com.keviin010.sqlserver.model.Producto;
import java.math.BigDecimal;
import java.sql.SQLException;

public final class App {
    private App() { }

    public static void main(String[] args) throws SQLException {
        if (args.length != 1 || !"--demo".equals(args[0])) {
            System.out.println("Uso: mvn exec:java -Dexec.args=--demo");
            System.out.println("La demostración crea, consulta, actualiza y elimina un producto de ejemplo.");
            return;
        }
        ProductoDao dao = new ProductoDaoImpl();
        Producto producto = dao.crear(new Producto("Producto de demostración", new BigDecimal("19.99"), 5));
        try {
            System.out.println("Creado: " + producto);
            System.out.println("Búsqueda: " + dao.buscarPorId(producto.getId()));
            producto.setStock(10);
            System.out.println("Actualizado: " + dao.actualizar(producto));
            dao.listar().forEach(System.out::println);
        } finally {
            System.out.println("Eliminado: " + dao.eliminar(producto.getId()));
        }
    }
}
