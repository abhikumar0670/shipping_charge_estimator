package com.ecommerce.shipping.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger / OpenAPI configuration.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI shippingChargeOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("E-Commerce Shipping Charge Estimator API")
                        .description("API for estimating shipping charges based on distance, "
                                + "weight, transport mode, and delivery speed.")
                        .version("1.0.0"));
    }
}
