package mx.uam.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
            .info(new Info()
                .title("API de Inventario - UAM")
                .description("CRUD de Productos, Categorias y Movimientos con Spring Boot - Joshua Cabriales")
                .version("1.0")
            );
    }
}
