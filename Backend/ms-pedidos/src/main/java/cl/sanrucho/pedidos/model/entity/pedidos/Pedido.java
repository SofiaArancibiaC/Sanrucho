package cl.sanrucho.pedidos.model.entity.pedidos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import cl.sanrucho.pedidos.model.enums.EstadoPedido;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Pedido de la tienda. idUsuario es una referencia logica al microservicio
 * de usuarios (sin foreign key fisica).
 */
@Entity
@Table(name = "pedidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer id;

    @Column(name = "id_usuario", nullable = false)
    private Integer idUsuario;

    @Column(name = "fecha_compra")
    private LocalDateTime fechaCompra;

    @Column(name = "total", nullable = false, precision = 10, scale = 0)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", length = 50)
    private EstadoPedido estado;

    /** Datos de la compra que antes solo vivian en localStorage del frontend. */
    @Column(name = "codigo_boleta", length = 50)
    private String codigoBoleta;

    @Column(name = "envio", precision = 10, scale = 0)
    private BigDecimal envio;

    @Column(name = "metodo_pago", length = 20)
    private String metodoPago;

    @Column(name = "tipo_tarjeta", length = 20)
    private String tipoTarjeta;

    @Column(name = "codigo_seguimiento", length = 50)
    private String codigoSeguimiento;

    @Column(name = "direccion_despacho", length = 255)
    private String direccionDespacho;

    @Column(name = "fecha_despacho")
    private LocalDate fechaDespacho;

    @Column(name = "hora_despacho", length = 10)
    private String horaDespacho;

    @Column(name = "observaciones", length = 500)
    private String observaciones;
}
