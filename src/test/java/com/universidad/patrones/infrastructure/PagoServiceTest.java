package com.universidad.patrones.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PagoServiceTest {

    private PagoService pagoService;

    @BeforeEach
    void setUp() {
        pagoService = new PagoService();
    }

    @Test
    void procesarPagoValido() {
        assertTrue(pagoService.procesar(100.0));
    }

    @Test
    void procesarPagoInvalidoNegativo() {
        assertFalse(pagoService.procesar(-10.0));
    }

    @Test
    void procesarPagoInvalidoCero() {
        assertFalse(pagoService.procesar(0.0));
    }

    @Test
    void reembolsarSeEjecutaCorrectamente() {
        // En este laboratorio solo imprime por consola, pero valida la ejecución
        pagoService.reembolsar(50.0);
        assertTrue(true);
    }
}
