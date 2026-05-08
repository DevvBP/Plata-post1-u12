package com.universidad.patrones.controller;

import com.universidad.patrones.service.PedidoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/procesar")
    public String procesarPedido(
            @RequestParam String tipoPedido,
            @RequestParam String tipoCliente,
            @RequestParam int cantidad,
            @RequestParam double precio) {
        return pedidoService.procesarPedido(tipoPedido, tipoCliente, cantidad, precio);
    }

    @DeleteMapping("/{id}/cancelar")
    public String cancelarPedido(@PathVariable String id, @RequestParam String motivo) {
        return pedidoService.cancelarPedido(id, motivo);
    }
}
