package cl.sanrucho.usuarios.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Rol del usuario dentro del sistema")
public enum Rol {
    DUENO,
    ADMIN,
    CLIENTE
}
