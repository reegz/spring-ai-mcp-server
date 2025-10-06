package za.co.reegz.ai.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.*;

@Configuration
class OpenApiConfig {
    @Bean
    GroupedOpenApi mcpGroup() {
        return GroupedOpenApi.builder()
                .group("mcp")
                .pathsToMatch("/mcp/**")
                .build();
    }
}
