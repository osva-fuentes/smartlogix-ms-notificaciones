package com.proyectofullstack.notificaciones.Event;

import org.springframework.context.ApplicationEvent;
import lombok.Getter;

@Getter
public class NotificacionEvent extends ApplicationEvent {
    private final String mensaje;
    private final Long pedidoId;

    public NotificacionEvent(Object source, String mensaje, Long pedidoId) {
        super(source);
        this.mensaje = mensaje;
        this.pedidoId = pedidoId;
    }
}