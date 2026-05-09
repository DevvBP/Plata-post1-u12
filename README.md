# Laboratorio: Integracion de Patrones y Arquitecturas

Laboratorio correspondiente a la Unidad 12, Post-Contenido 1.
Este proyecto demuestra la refactorizacion de un sistema monolítico fuertemente acoplado aplicando patrones de diseno tacticos (GoF) y protegiendo la arquitectura limpia resultante mediante pruebas automatizadas con ArchUnit.

## Tabla de Metricas SonarQube (Antes vs Despues)

| Metrica | Antes (Acoplado) | Despues (Refactorizado) | Impacto |
|---|---|---|---|
| Complejidad Ciclomatica | Alta (Multiples if-else anidados) | Baja (Delegacion por polimorfismo) | Mejora mantenibilidad |
| Code Smells | Multiples advertencias | 0 Code Smells | Cumplimiento Clean Code |
| Cobertura de Codigo | 0% | > 80% (100% en clases core) | Seguridad al modificar |
| Quality Gate | Failed | Passed | Apto para CI/CD |

## Justificacion Arquitectonica y Patrones Aplicados

El sistema original (`PedidoService`) presentaba un alto grado de acoplamiento, violando principios SOLID (Single Responsibility, Open/Closed). Para resolver esto, se aplicaron los siguientes patrones:

### 1. Factory (Creacional)
- **Problema:** La creacion de los distintos tipos de pedidos (Express, Estandar, Programado) estaba harcodeada mediante estructuras condicionales en el servicio.
- **Solucion:** Se implemento `PedidoFactory` para centralizar la logica de instanciacion. Esto permite agregar nuevos tipos de pedidos en el futuro sin modificar la logica existente (cumpliendo OCP).

### 2. Strategy (Comportamiento)
- **Problema:** El calculo de descuentos estaba anidado dentro del servicio principal dependiendo del tipo de cliente.
- **Solucion:** Se creo la interfaz `DescuentoStrategy` con implementaciones especificas (`VipDescuentoStrategy`, `RegularDescuentoStrategy`, `NuevoClienteDescuentoStrategy`). La seleccion de la estrategia en tiempo de ejecucion elimina los condicionales complejos.

### 3. Observer (Comportamiento)
- **Problema:** El envio de notificaciones (Email, SMS) bloqueaba el flujo principal y acoplaba el dominio a detalles de infraestructura.
- **Solucion:** Se utilizo `ApplicationEventPublisher` de Spring para emitir un evento de dominio (`PedidoConfirmadoEvent`). Los listeners en la capa de infraestructura reaccionan asincronamente, desacoplando el dominio de los canales de notificacion.

### 4. Facade (Estructural)
- **Problema:** El controlador REST delegaba a un servicio monolito que hacia llamadas a multiples subsistemas (Inventario, Pagos), conociendo demasiados detalles de implementacion.
- **Solucion:** `ProcesamientoPedidoFacade` orquesta la Factory, la Strategy y los servicios de infraestructura. El controlador ahora solo interactua con una unica interfaz limpia.

## Pruebas de Arquitectura con ArchUnit

Se implementaron reglas automatizadas en `ArquitecturaTest` para asegurar que el diseno limpio no se degrade con futuros commits:

1. Aislamiento del Dominio: Las clases en `domain` no pueden depender de `controller` o `infrastructure`.
2. Convencion de Nombres: Las clases en el paquete `facade` deben terminar en `Facade`.
3. Direccion de Dependencias: El controlador solo debe depender de la capa Facade, no acceder directamente a infraestructura o dominio.
4. Implementacion de Interfaces: Las clases de estrategia deben implementar la interfaz correcta `DescuentoStrategy`.

Estas reglas garantizan el cumplimiento de una arquitectura hexagonal / por capas.
