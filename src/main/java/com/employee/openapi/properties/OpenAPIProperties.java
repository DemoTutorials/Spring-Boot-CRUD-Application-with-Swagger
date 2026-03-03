package com.employee.openapi.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "openapi")
@Getter
@Setter
public class OpenAPIProperties {
    private String title;
    private String description;
    private String version;
    private Contact contact = new Contact();
    private License license = new License();
    private List<Server> servers;
    private List<Tag> tags;

    @Getter
    @Setter
    public static class Contact {
        private String name;
        private String email;
        private String url;
    }

    @Getter
    @Setter
    public static class License {
        private String name;
        private String url;
    }

    @Getter
    @Setter
    public static class Server {
        private String url;
        private String description;
    }

    @Getter
    @Setter
    public static class Tag {
        private String name;
        private String description;
    }
}
