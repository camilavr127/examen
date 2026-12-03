package com.abarrotes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI abarrotesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Inventario - Bodega Don Lucho")
                        .version("1.0.0")
                        .description("API REST para gestionar las categorías y los productos "
                                + "del inventario de la bodega Don Lucho. Pensada para ser "
                                + "consumida por la futura aplicación de caja.")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo - Bodega Don Lucho")
                                .email("soporte@bodegadonlucho.pe")))
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Servidor local de desarrollo")))
                .tags(List.of(
                        new Tag().name("Categorías")
                                .description("Operaciones sobre las categorías de productos"),
                        new Tag().name("Productos")
                                .description("Operaciones sobre el inventario de productos")));
    }
}
