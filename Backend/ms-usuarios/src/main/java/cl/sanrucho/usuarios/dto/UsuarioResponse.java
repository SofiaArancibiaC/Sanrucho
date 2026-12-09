package cl.sanrucho.usuarios.dto;

import java.time.LocalDateTime;

import cl.sanrucho.usuarios.model.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Informacion publica de un usuario")
public class UsuarioResponse {

    @Schema(description = "Identificador unico del usuario", example = "3")
    private Integer idUsuario;

    @Schema(description = "RUN chileno del usuario", example = "33333333-3")
    private String run;

    @Schema(description = "Nombre del usuario", example = "Camila")
    private String nombre;

    @Schema(description = "Apellidos del usuario", example = "Soto Perez")
    private String apellidos;

    @Schema(description = "Correo electronico del usuario", example = "camila@gmail.com")
    private String email;

    @Schema(description = "Fecha y hora de registro", example = "2026-11-24T01:00:00")
    private LocalDateTime fechaRegistro;

    @Schema(description = "Fecha de nacimiento en formato ISO (yyyy-MM-dd)", example = "2000-03-15")
    private java.time.LocalDate fechaNacimiento;

    @Schema(description = "Identificador de la region", example = "1")
    private Integer regionId;

    @Schema(description = "Identificador de la comuna", example = "1")
    private Integer comunaId;

    @Schema(description = "Direccion particular", example = "Calle Falsa 123")
    private String direccion;

    @Schema(description = "Telefono de contacto", example = "934567890")
    private String telefono;

    @Schema(description = "Estado del usuario", example = "Activo")
    private String estado;

    @Schema(description = "Rol del usuario", example = "CLIENTE",
            allowableValues = {"DUENO", "ADMIN", "CLIENTE"})
    private Rol rol;
}
