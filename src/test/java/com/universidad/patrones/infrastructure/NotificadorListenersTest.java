package com.universidad.patrones.infrastructure;

import com.universidad.patrones.domain.PedidoEstandar;
import com.universidad.patrones.domain.event.PedidoConfirmadoEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class NotificadorListenersTest {

    @Test
    void emailListenerSeEjecutaSinError() {
        EmailNotificadorListener listener = new EmailNotificadorListener();
        PedidoConfirmadoEvent evento = new PedidoConfirmadoEvent(this, new PedidoEstandar(1, 100), 100.0);
        
        assertDoesNotThrow(() -> listener.onPedidoConfirmado(evento));
    }

    @Test
    void smsListenerSeEjecutaSinError() {
        SmsNotificadorListener listener = new SmsNotificadorListener();
        PedidoConfirmadoEvent evento = new PedidoConfirmadoEvent(this, new PedidoEstandar(1, 100), 100.0);
        
        assertDoesNotThrow(() -> listener.onPedidoConfirmado(evento));
    }
}
