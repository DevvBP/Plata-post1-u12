package com.universidad.patrones.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoFactoryTest {

    private final PedidoFactory factory = new PedidoFactory();

    @Test
    void creaExpressCorrecto() {
        Pedido p = factory.crear("EXPRESS", 5, 100.0);
        assertInstanceOf(PedidoExpress.class, p);
        assertEquals("EXPRESS", p.getTipo());
        assertEquals(5, p.getCantidad());
        assertEquals(100.0, p.getPrecioUnitario());
        assertEquals(500.0, p.getTotal());
    }

    @Test
    void creaProgramadoCorrecto() {
        Pedido p = factory.crear("PROGRAMADO", 3, 200.0);
        assertInstanceOf(PedidoProgramado.class, p);
        assertEquals("PROGRAMADO", p.getTipo());
        assertEquals(600.0, p.getTotal());
    }

    @Test
    void creaEstandarPorDefecto() {
        Pedido p = factory.crear("ESTANDAR", 2, 50.0);
        assertInstanceOf(PedidoEstandar.class, p);
        assertEquals("ESTANDAR", p.getTipo());
    }

    @Test
    void creaEstandarCuandoTipoDesconocido() {
        Pedido p = factory.crear("OTRO", 1, 10.0);
        assertInstanceOf(PedidoEstandar.class, p);
    }

    @Test
    void tipoEnMinusculasNormalizaCorrectamente() {
        Pedido p = factory.crear("express", 1, 10.0);
        assertInstanceOf(PedidoExpress.class, p);
    }

    @Test
    void pedidoToStringContieneInformacion() {
        Pedido p = factory.crear("EXPRESS", 4, 75.0);
        String str = p.toString();
        assertTrue(str.contains("EXPRESS"));
        assertTrue(str.contains("4"));
    }
}
