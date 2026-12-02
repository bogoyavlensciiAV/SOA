package jpchs.isuApp.client;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.RestClientBuilder;

import java.net.URI;

@ApplicationScoped
public class StudyGroupClientFactory {

    @Inject
    @ConfigProperty(name = "study-groups.base-url", defaultValue = "https://HELIOS_HOST:MULE_PORT")
    String baseUrl;

    public StudyGroupClient create() {
        return RestClientBuilder.newBuilder()
                .baseUri(URI.create(baseUrl))
                .register(UpstreamErrorMapper.class)
                .build(StudyGroupClient.class);
    }
}