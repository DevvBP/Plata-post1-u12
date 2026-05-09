package com.universidad.patrones.controller;

import com.universidad.patrones.facade.ProcesamientoPedidoFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PedidoControllerTest {

    private ProcesamientoPedidoFacade facade;
    private PedidoController controller;

    @BeforeEach
    void setUp() {
        facade = mock(ProcesamientoPedidoFacade.class);
        controller = new PedidoController(facade);
    }

    @Test
    void procesarPedidoDelegaAFacade() {
        when(facade.procesar("EXPRESS", "VIP", 2, 100.0))
                .thenReturn("OK");

        String resultado = controller.procesarPedido("EXPRESS", "VIP", 2, 100.0);

        assertEquals("OK", resultado);
    }
}
