package com.keviin010.sqlserver.model;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ProductoTest {
    @Test
    void conservaLosDatosDelConstructor() {
        Producto producto = new Producto(7, "Teclado", new BigDecimal("29.90"), 12);
        assertAll(
                () -> assertEquals(7, producto.getId()),
                () -> assertEquals("Teclado", producto.getNombre()),
                () -> assertEquals(new BigDecimal("29.90"), producto.getPrecio()),
                () -> assertEquals(12, producto.getStock()),
                () -> assertTrue(producto.toString().contains("Teclado"))
        );
    }

    @Test
    void permiteActualizarSusPropiedades() {
        Producto producto = new Producto();
        producto.setId(3);
        producto.setNombre("Ratón");
        producto.setPrecio(new BigDecimal("15.00"));
        producto.setStock(4);
        assertAll(
                () -> assertEquals(3, producto.getId()),
                () -> assertEquals("Ratón", producto.getNombre()),
                () -> assertEquals(new BigDecimal("15.00"), producto.getPrecio()),
                () -> assertEquals(4, producto.getStock())
        );
    }
}
