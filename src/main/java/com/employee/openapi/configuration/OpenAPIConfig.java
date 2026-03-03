package com.employee.openapi.configuration;

import com.employee.openapi.properties.OpenAPIProperties;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class OpenAPIConfig {
    private final OpenAPIProperties openAPIProperties;

    public OpenAPIConfig(OpenAPIProperties openAPIProperties) {
        this.openAPIProperties = openAPIProperties;
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(openAPIProperties.getTitle())
                        .description(openAPIProperties.getDescription())
                        .version(openAPIProperties.getVersion())
                        .contact(new Contact()
                                .name(openAPIProperties.getContact().getName())
                                .email(openAPIProperties.getContact().getEmail())
                                .url(openAPIProperties.getContact().getUrl()))
                        .license(new License()
                                .name(openAPIProperties.getLicense().getName())
                                .url(openAPIProperties.getLicense().getUrl())))
                .servers(mapServers(openAPIProperties.getServers()))
                .tags(mapTags(openAPIProperties.getTags()));
    }

    private List<Server> mapServers(List<OpenAPIProperties.Server> serverProps) {
        return serverProps.stream()
                .map(s -> new Server()
                        .url(s.getUrl())
                        .description(s.getDescription()))
                .collect(Collectors.toList());
    }

    private List<Tag> mapTags(List<OpenAPIProperties.Tag> tagProps) {
        return tagProps.stream()
                .map(t -> new Tag()
                        .name(t.getName())
                        .description(t.getDescription()))
                .collect(Collectors.toList());
    }
}
