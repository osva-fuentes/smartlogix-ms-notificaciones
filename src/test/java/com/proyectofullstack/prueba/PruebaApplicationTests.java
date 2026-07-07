package com.proyectofullstack.prueba;

import com.proyectofullstack.notificaciones.Event.NotificacionEvent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificacionEventTest {

    @Test
    void testNotificacionEvent_CreaEventoCorrectamente() {
        // Arrange
        Object source = new Object();
        String mensaje = "Stock critico";
        Long pedidoId = 1L;

        // Act
        NotificacionEvent event = new NotificacionEvent(source, mensaje, pedidoId);

        // Assert
        assertNotNull(event);
        assertEquals("Stock critico", event.getMensaje());
        assertEquals(1L, event.getPedidoId());
    }
}