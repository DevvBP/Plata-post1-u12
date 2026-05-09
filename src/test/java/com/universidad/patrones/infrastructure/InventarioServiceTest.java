package com.universidad.patrones.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventarioServiceTest {

    private InventarioService inventario;

    @BeforeEach
    void setUp() {
        inventario = new InventarioService();
    }

    @Test
    void reservarRetornaTrueCuandoHayStock() {
        assertTrue(inventario.reservar(10));
    }

    @Test
    void reservarRetornaFalseCuandoNoHayStock() {
        assertFalse(inventario.reservar(200));
    }

    @Test
    void restaurarAumentaStockDisponible() {
        inventario.reservar(90);
        inventario.restaurar(90);
        assertTrue(inventario.reservar(50));
    }

    @Test
    void reservarTodoElStockDisponible() {
        assertTrue(inventario.reservar(100));
    }

    @Test
    void reservarSuperandoStockRetornaFalse() {
        assertTrue(inventario.reservar(50));
        assertFalse(inventario.reservar(60));
    }
}
