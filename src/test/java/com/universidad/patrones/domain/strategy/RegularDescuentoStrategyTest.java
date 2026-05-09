package com.universidad.patrones.domain.strategy;

import com.universidad.patrones.domain.PedidoEstandar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegularDescuentoStrategyTest {

    private RegularDescuentoStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new RegularDescuentoStrategy();
    }

    @Test
    void descuento10CuandoCantidadSuperior20() {
        var pedido = new PedidoEstandar(21, 100.0);
        assertEquals(10.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuento5CuandoCantidadEntre11y20() {
        var pedido = new PedidoEstandar(11, 100.0);
        assertEquals(5.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuento5CuandoCantidadExactamente20() {
        var pedido = new PedidoEstandar(20, 100.0);
        assertEquals(5.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void sinDescuentoCuandoCantidadMenorIgual10() {
        var pedido = new PedidoEstandar(10, 100.0);
        assertEquals(0.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void sinDescuentoCuandoCantidadEs1() {
        var pedido = new PedidoEstandar(1, 100.0);
        assertEquals(0.0, strategy.calcular(pedido), 0.001);
    }
}
