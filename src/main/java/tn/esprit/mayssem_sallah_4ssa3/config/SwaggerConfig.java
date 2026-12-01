package tn.esprit.mayssem_sallah_4ssa3.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Mayssem Sallah 4SSA3 API")
                        .description("Car Rental Management REST API")
                        .version("1.0.0"));
    }
}
