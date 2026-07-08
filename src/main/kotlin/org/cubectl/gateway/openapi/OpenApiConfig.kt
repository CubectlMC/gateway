package org.cubectl.gateway.openapi

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun openApi(): OpenAPI =
        OpenAPI()
            .info(
                Info()
                    .title("Cubectl Gateway API")
                    .version("v1")
                    .description("Gateway endpoints and routed Cubectl API entrypoint")
            )
}
