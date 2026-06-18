package com.proyectofullstack.notificaciones.Event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NotificacionListener {

    @EventListener
    public void manejarEvento(NotificacionEvent event) {
        log.warn("NOTIFICACIÓN [Observer]: Mensaje='{}' | Pedido ID={}",
            event.getMensaje(), event.getPedidoId());
    }
}