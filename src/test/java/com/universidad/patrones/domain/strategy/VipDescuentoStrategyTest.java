package com.universidad.patrones.domain.strategy;

import com.universidad.patrones.domain.PedidoEstandar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VipDescuentoStrategyTest {

    private VipDescuentoStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new VipDescuentoStrategy();
    }

    @Test
    void descuentoMayor30CuandoCantidadSuperior10() {
        var pedido = new PedidoEstandar(11, 100.0);
        assertEquals(30.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuento20CuandoCantidadEntre6y10() {
        var pedido = new PedidoEstandar(6, 100.0);
        assertEquals(20.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuento20CuandoCantidadExactamente10() {
        var pedido = new PedidoEstandar(10, 100.0);
        assertEquals(20.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuento15CuandoCantidadMenorIgual5() {
        var pedido = new PedidoEstandar(5, 100.0);
        assertEquals(15.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuento15CuandoCantidadEs1() {
        var pedido = new PedidoEstandar(1, 50.0);
        assertEquals(7.5, strategy.calcular(pedido), 0.001);
    }
}
