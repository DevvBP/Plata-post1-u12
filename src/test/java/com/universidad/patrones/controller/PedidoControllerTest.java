package com.universidad.patrones.controller;

import com.universidad.patrones.facade.ProcesamientoPedidoFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoControllerTest {

    private PedidoController controller;

    @BeforeEach
    void setUp() {
        // Mock manual de la fachada
        ProcesamientoPedidoFacade facade = new ProcesamientoPedidoFacade(null, null, null, null, null, null, null) {
            @Override
            public String procesar(String tipoPedido, String tipoCliente, int cantidad, double precio) {
                return "OK";
            }
        };
        controller = new PedidoController(facade);
    }

    @Test
    void procesarPedidoDelegaAFacade() {
        String resultado = controller.procesarPedido("EXPRESS", "VIP", 2, 100.0);
        assertEquals("OK", resultado);
    }
}
