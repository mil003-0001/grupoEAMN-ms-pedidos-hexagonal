package com.ejemplo.pedidos.infrastructure.adapter.in.rest;

import java.math.BigDecimal;
import com.ejemplo.pedidos.application.RegistrarPedidoUseCase;
import com.ejemplo.pedidos.domain.model.Pedido;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final RegistrarPedidoUseCase casoUso;

    public PedidoController(RegistrarPedidoUseCase casoUso) {
        this.casoUso = casoUso;
    }

    public record Solicitud(
            @Min(1) int cantidad,
            @NotNull @DecimalMin("0.01") BigDecimal precioUnitario) {
    }

    @PostMapping
    public ResponseEntity<Pedido> registrar(@Valid @RequestBody Solicitud s) {
        Pedido pedido = casoUso.registrar(s.cantidad(), s.precioUnitario());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }
}
