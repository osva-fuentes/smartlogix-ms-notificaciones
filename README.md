# ms-notificaciones

Microservicio de notificaciones de SmartLogix SaaS. Implementa el patrón Observer mediante eventos de Spring para reaccionar a sucesos del sistema sin acoplamiento directo entre componentes.

## Patrón de diseño implementado

| Patrón | Ubicación | Propósito |
|---|---|---|
| Observer | `NotificacionEvent` + `NotificacionListener` | El Listener reacciona automáticamente a eventos publicados, sin que el emisor conozca al receptor |

## Tecnologías

- Java 21
- Spring Boot 3.5.14
- Spring ApplicationEventPublisher
- Lombok
- Docker

## DTO implementados

- `NotificacionRequestDTO`: datos de entrada para publicar una notificación (mensaje, pedidoId).

## Endpoints

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/notificaciones/enviar?mensaje=X&pedidoId=N` | Publica un evento que el Listener captura automáticamente |
| GET | `/api/notificaciones/health` | Verifica que el servicio está activo |

## Cómo ejecutar localmente

### Requisitos
- Java 21
- Maven 3.9+

### Con Maven

```bash
mvn clean package -DskipTests
java -jar target/ms-notificaciones-0.0.1-SNAPSHOT.jar
```

El servicio queda disponible en `http://localhost:8083`.

### Con Docker

```bash
docker build -t ms-notificaciones .
docker run -p 8083:8083 ms-notificaciones
```

## Cómo probar

```bash
curl -X POST "http://localhost:8083/api/notificaciones/enviar?mensaje=Stock+critico&pedidoId=1"
```

Revisa los logs de la aplicación — el `NotificacionListener` debe registrar el evento automáticamente sin que el Controller lo invoque directamente.

## Estructura del proyecto

```
src/main/java/com/proyectofullstack/notificaciones/
├── Controller/   NotificacionController
├── Event/        NotificacionEvent, NotificacionListener
└── NotificacionesApplication.java
```
