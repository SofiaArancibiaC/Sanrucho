package cl.sanrucho.pedidos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequest {

    @NotNull(message = "El usuario es obligatorio")
    @Positive(message = "El ID del usuario debe ser positivo")
    private Integer idUsuario;

    @NotEmpty(message = "El pedido debe tener al menos un producto")
    @Valid
    private List<ItemPedidoRequest> items;

    // Datos del checkout que deben persistirse para que la boleta mostrada
    // al pagar sea identica a la del historial y del panel de administracion.
    private String codigoBoleta;
    private BigDecimal envio;
    private String metodoPago;
    private String tipoTarjeta;
    private String codigoSeguimiento;
    private String direccionDespacho;
    private LocalDate fechaDespacho;
    private String horaDespacho;
    private String observaciones;
}
