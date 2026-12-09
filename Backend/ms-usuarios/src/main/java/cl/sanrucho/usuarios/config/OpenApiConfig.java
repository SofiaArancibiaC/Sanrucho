package cl.sanrucho.usuarios.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

/**
 * Configuracion de Swagger / OpenAPI para ms-usuarios.
 *
 * Define la informacion general, los servidores disponibles y el esquema de
 * seguridad JWT para que los endpoints protegidos puedan probarse desde la
 * propia interfaz de Swagger usando el boton "Authorize".
 */
@Configuration
public class OpenApiConfig {

    private static final String ESQUEMA_SEGURIDAD = "bearerAuth";

    @Bean
    public OpenAPI usuariosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sanrucho - MS Usuarios")
                        .version("v1")
                        .description("Gestion de cuentas y autenticacion de la tienda Sanrucho. "
                                + "Expone el login/registro con JWT y el CRUD de usuarios. "
                                + "Los endpoints de /api/v1/auth/** son publicos; el resto requiere "
                                + "un token JWT valido en el header Authorization."))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:9001")
                                .description("Acceso directo al microservicio"),
                        new Server()
                                .url("http://localhost:9000")
                                .description("API Gateway (punto de entrada del frontend)")))
                .addSecurityItem(new SecurityRequirement().addList(ESQUEMA_SEGURIDAD))
                .components(new Components()
                        .addSecuritySchemes(ESQUEMA_SEGURIDAD,
                                new SecurityScheme()
                                        .name(ESQUEMA_SEGURIDAD)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Token JWT obtenido en POST /api/v1/auth/login")));
    }
}
