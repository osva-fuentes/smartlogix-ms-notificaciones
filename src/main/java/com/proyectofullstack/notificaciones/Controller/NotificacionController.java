package com.proyectofullstack.notificaciones.Controller;

import com.proyectofullstack.notificaciones.Event.NotificacionEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final ApplicationEventPublisher eventPublisher;

    NotificacionController(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @PostMapping("/enviar")
    public ResponseEntity<String> enviarNotificacion(
            @RequestParam String mensaje,
            @RequestParam Long pedidoId) {

        eventPublisher.publishEvent(new NotificacionEvent(this, mensaje, pedidoId));
        return ResponseEntity.ok("Notificación publicada via Observer Pattern");
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("ms-notificaciones activo - Observer Pattern operativo");
    }
}