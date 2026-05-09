package com.universidad.patrones.facade;

import com.universidad.patrones.domain.Pedido;
import com.universidad.patrones.domain.PedidoEstandar;
import com.universidad.patrones.domain.PedidoFactory;
import com.universidad.patrones.domain.event.PedidoConfirmadoEvent;
import com.universidad.patrones.domain.strategy.DescuentoStrategy;
import com.universidad.patrones.domain.strategy.NuevoClienteDescuentoStrategy;
import com.universidad.patrones.domain.strategy.RegularDescuentoStrategy;
import com.universidad.patrones.domain.strategy.VipDescuentoStrategy;
import com.universidad.patrones.infrastructure.InventarioService;
import com.universidad.patrones.infrastructure.PagoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class ProcesamientoPedidoFacadeTest {

    private PedidoFactory factory;
    private VipDescuentoStrategy vipStrategy;
    private RegularDescuentoStrategy regularStrategy;
    private NuevoClienteDescuentoStrategy nuevoClienteStrategy;
    private InventarioService inventarioService;
    private PagoService pagoService;
    private ApplicationEventPublisher publisher;

    private ProcesamientoPedidoFacade facade;

    @BeforeEach
    void setUp() {
        factory = mock(PedidoFactory.class);
        vipStrategy = mock(VipDescuentoStrategy.class);
        regularStrategy = mock(RegularDescuentoStrategy.class);
        nuevoClienteStrategy = mock(NuevoClienteDescuentoStrategy.class);
        inventarioService = mock(InventarioService.class);
        pagoService = mock(PagoService.class);
        publisher = mock(ApplicationEventPublisher.class);

        facade = new ProcesamientoPedidoFacade(
                factory, vipStrategy, regularStrategy, nuevoClienteStrategy,
                inventarioService, pagoService, publisher);
    }

    @Test
    void procesarFallaPorInventario() {
        when(factory.crear(anyString(), anyInt(), anyDouble()))
                .thenReturn(new PedidoEstandar(1000, 10));
        when(regularStrategy.calcular(any(Pedido.class))).thenReturn(0.0);
        when(inventarioService.reservar(anyInt())).thenReturn(false);

        String resultado = facade.procesar("ESTANDAR", "REGULAR", 1000, 10);

        assertEquals("ERROR: Stock insuficiente", resultado);
        verify(pagoService, never()).procesar(anyDouble());
        verify(publisher, never()).publishEvent(any());
    }

    @Test
    void procesarFallaPorPagoYRestableceInventario() {
        when(factory.crear(anyString(), anyInt(), anyDouble()))
                .thenReturn(new PedidoEstandar(10, 100));
        when(regularStrategy.calcular(any(Pedido.class))).thenReturn(0.0);
        when(inventarioService.reservar(10)).thenReturn(true);
        when(pagoService.procesar(1000.0)).thenReturn(false);

        String resultado = facade.procesar("ESTANDAR", "REGULAR", 10, 100);

        assertEquals("ERROR: Pago fallido", resultado);
        verify(inventarioService).restaurar(10);
        verify(publisher, never()).publishEvent(any());
    }

    @Test
    void procesarExitoYPublicaEventoVip() {
        Pedido pedido = new PedidoEstandar(5, 100);
        when(factory.crear("ESTANDAR", 5, 100)).thenReturn(pedido);
        when(vipStrategy.calcular(pedido)).thenReturn(50.0);
        when(inventarioService.reservar(5)).thenReturn(true);
        when(pagoService.procesar(450.0)).thenReturn(true);

        String resultado = facade.procesar("ESTANDAR", "VIP", 5, 100);

        assertTrue(resultado.contains("OK"));
        assertTrue(resultado.contains("Total: $450.0"));
        
        ArgumentCaptor<PedidoConfirmadoEvent> captor = ArgumentCaptor.forClass(PedidoConfirmadoEvent.class);
        verify(publisher).publishEvent(captor.capture());
        
        assertEquals(450.0, captor.getValue().getTotal());
        assertEquals(pedido, captor.getValue().getPedido());
    }
    
    @Test
    void procesarExitoNuevoCliente() {
        Pedido pedido = new PedidoEstandar(1, 100);
        when(factory.crear("ESTANDAR", 1, 100)).thenReturn(pedido);
        when(nuevoClienteStrategy.calcular(pedido)).thenReturn(5.0);
        when(inventarioService.reservar(1)).thenReturn(true);
        when(pagoService.procesar(95.0)).thenReturn(true);

        String resultado = facade.procesar("ESTANDAR", "NUEVO", 1, 100);

        assertTrue(resultado.contains("OK"));
        assertTrue(resultado.contains("Descuento: $5.0"));
    }
}
