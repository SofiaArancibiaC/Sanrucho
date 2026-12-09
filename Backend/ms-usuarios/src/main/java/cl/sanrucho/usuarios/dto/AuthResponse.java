package cl.sanrucho.usuarios.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta de autenticacion con el token JWT y los datos del usuario")
public class AuthResponse {

    @Schema(description = "Token JWT que debe enviarse en el header Authorization: Bearer <token>",
            example = "eyJhbGciOiJIUzM4NCJ9...")
    private String token;

    @Schema(description = "Datos publicos del usuario autenticado")
    private UsuarioResponse usuario;
}
