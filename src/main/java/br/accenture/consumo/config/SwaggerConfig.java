package br.accenture.consumo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestão de Pessoas")
                        .version("1.0")
                        .description("Sistema para cadastro e controle de endereços utilizando Spring Boot, H2 e a API VIACEP.")
                        .contact(new Contact()
                                .name("André Vinícius Barros Macambira")
                                .email("andrev.macambira@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
}
