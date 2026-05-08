package com.universidad.patrones.service;

import org.springframework.stereotype.Service;

/**
 * Servicio monolítico con alta complejidad ciclomática.
 * Agrupa lógica de creación, descuentos, notificaciones e infraestructura
 * sin separación de responsabilidades.
 */
@Service
public class PedidoService {

    public String procesarPedido(String tipoPedido, String tipoCliente, int cantidad, double precio) {

        // Creación de objetos sin Factory
        String pedido;
        if (tipoPedido.equals("EXPRESS")) {
            pedido = "Pedido Express - Cantidad: " + cantidad + " - Precio base: " + precio;
        } else if (tipoPedido.equals("ESTANDAR")) {
            pedido = "Pedido Estándar - Cantidad: " + cantidad + " - Precio base: " + precio;
        } else if (tipoPedido.equals("PROGRAMADO")) {
            pedido = "Pedido Programado - Cantidad: " + cantidad + " - Precio base: " + precio;
        } else {
            pedido = "Pedido Desconocido - Cantidad: " + cantidad + " - Precio base: " + precio;
        }

        // Cálculo de descuento sin Strategy
        double descuento = 0;
        if (tipoCliente.equals("VIP")) {
            if (cantidad > 10) {
                descuento = precio * 0.30;
            } else if (cantidad > 5) {
                descuento = precio * 0.20;
            } else {
                descuento = precio * 0.15;
            }
        } else if (tipoCliente.equals("REGULAR")) {
            if (cantidad > 20) {
                descuento = precio * 0.10;
            } else if (cantidad > 10) {
                descuento = precio * 0.05;
            } else {
                descuento = 0;
            }
        } else if (tipoCliente.equals("NUEVO")) {
            descuento = precio * 0.05;
        } else {
            descuento = 0;
        }

        double total = (precio * cantidad) - descuento;

        // Validación de inventario sin Facade
        int stockDisponible = 100;
        if (cantidad > stockDisponible) {
            System.out.println("INVENTARIO: Stock insuficiente para " + cantidad + " unidades");
            return "ERROR: Stock insuficiente";
        }
        System.out.println("INVENTARIO: Reservando " + cantidad + " unidades del stock");

        // Procesamiento de pago sin Facade
        if (total <= 0) {
            System.out.println("PAGO: Total inválido: " + total);
            return "ERROR: Total inválido";
        }
        System.out.println("PAGO: Procesando cobro de $" + total);
        System.out.println("PAGO: Verificando cuenta bancaria...");
        System.out.println("PAGO: Aplicando cargo...");

        // Notificaciones sin Observer
        System.out.println("NOTIFICACION EMAIL: Estimado cliente, su " + pedido + " fue confirmado. Total: $" + total);
        System.out.println("NOTIFICACION SMS: Pedido confirmado. Total a pagar: $" + total);
        System.out.println("NOTIFICACION PUSH: Pedido en camino!");

        // Actualización de inventario sin Facade
        System.out.println("INVENTARIO: Actualizando stock. Nuevas existencias: " + (stockDisponible - cantidad));

        return "OK - " + pedido + " | Total: $" + total + " | Descuento: $" + descuento;
    }

    public String cancelarPedido(String idPedido, String motivo) {
        if (idPedido == null || idPedido.isEmpty()) {
            System.out.println("ERROR: ID de pedido nulo");
            return "ERROR: ID nulo";
        }
        if (motivo == null || motivo.isEmpty()) {
            System.out.println("ERROR: Motivo vacío");
            return "ERROR: Motivo vacío";
        }

        // Revertir pago sin Facade
        System.out.println("PAGO: Iniciando reembolso para pedido " + idPedido);
        System.out.println("PAGO: Verificando elegibilidad de reembolso...");
        System.out.println("PAGO: Acreditando monto...");

        // Restaurar inventario sin Facade
        System.out.println("INVENTARIO: Restaurando unidades por cancelación de " + idPedido);

        // Notificaciones sin Observer
        System.out.println("NOTIFICACION EMAIL: Su pedido " + idPedido + " fue cancelado. Motivo: " + motivo);
        System.out.println("NOTIFICACION SMS: Pedido " + idPedido + " cancelado.");

        return "CANCELADO - Pedido: " + idPedido + " | Motivo: " + motivo;
    }
}
