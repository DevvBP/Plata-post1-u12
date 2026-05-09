package com.universidad.patrones.domain.strategy;

import com.universidad.patrones.domain.PedidoEstandar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NuevoClienteDescuentoStrategyTest {

    private final NuevoClienteDescuentoStrategy strategy = new NuevoClienteDescuentoStrategy();

    @Test
    void descuentoFijo5PorCiento() {
        var pedido = new PedidoEstandar(1, 200.0);
        assertEquals(10.0, strategy.calcular(pedido), 0.001);
    }

    @Test
    void descuentoEscalaConPrecioUnitario() {
        var pedido = new PedidoEstandar(1, 400.0);
        assertEquals(20.0, strategy.calcular(pedido), 0.001);
    }
}
