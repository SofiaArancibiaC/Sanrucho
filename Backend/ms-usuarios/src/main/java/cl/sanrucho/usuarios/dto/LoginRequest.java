package cl.sanrucho.usuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Credenciales para iniciar sesion")
public class LoginRequest {

    @NotBlank
    @Email
    @Schema(description = "Correo electronico registrado", example = "camila@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank
    @Schema(description = "Contrasena del usuario", example = "camila123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}
