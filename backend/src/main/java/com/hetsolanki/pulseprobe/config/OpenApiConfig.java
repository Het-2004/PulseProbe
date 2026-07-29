package com.hetsolanki.pulseprobe.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pulseProbeOpenApi() {

        return new OpenAPI()

                .info(

                        new Info()

                                .title("PulseProbe API")

                                .description("Production-grade URL Audit Service")

                                .version("1.0.0")

                                .contact(

                                        new Contact()

                                                .name("Het Solanki")

                                                .email("hetps2122004@gmail.com")
                                )
                )

                .externalDocs(

                        new ExternalDocumentation()

                                .description("GitHub Repository")

                                .url("https://github.com/Het-2004/PulseProbe")
                );

    }

}