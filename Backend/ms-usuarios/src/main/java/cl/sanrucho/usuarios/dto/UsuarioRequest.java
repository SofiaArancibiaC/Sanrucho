package cl.sanrucho.usuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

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
@Schema(description = "Datos para crear o actualizar un usuario")
public class UsuarioRequest {

    @Schema(description = "RUN chileno del usuario", example = "33333333-3")
    private String run;

    @NotBlank(message = "El nombre es obligatorio")
    @Schema(description = "Nombre del usuario", example = "Camila", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Schema(description = "Apellidos del usuario", example = "Soto Perez", requiredMode = Schema.RequiredMode.REQUIRED)
    private String apellidos;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    @Schema(description = "Correo electronico unico del usuario", example = "camila@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    // Vacía = no cambiar la contraseña (útil al editar un usuario).
    @Pattern(regexp = "^$|^.{4,10}$", message = "La contraseña debe tener entre 4 y 10 caracteres, o dejarse vacía para no cambiarla")
    @Schema(description = "Contrasena de 4 a 10 caracteres. En una actualizacion puede enviarse vacia "
            + "para conservar la contrasena actual.", example = "camila123")
    private String password;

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

    @Schema(description = "Estado del usuario. Si se omite al crear, se asigna 'Activo'", example = "Activo")
    private String estado;

    @Schema(description = "Rol del usuario. Si se omite al crear, se asigna CLIENTE",
            example = "CLIENTE", allowableValues = {"DUENO", "ADMIN", "CLIENTE"})
    private Rol rol;
}
