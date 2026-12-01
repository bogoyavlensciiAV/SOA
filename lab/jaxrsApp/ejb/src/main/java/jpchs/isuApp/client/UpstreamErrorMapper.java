package jpchs.isuApp.client;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

public class UpstreamErrorMapper implements ResponseExceptionMapper<WebApplicationException> {
    @Override
    public WebApplicationException toThrowable(Response response) {
        String body = response.hasEntity() ? response.readEntity(String.class) : null;

        Response.ResponseBuilder rb = Response.status(response.getStatus());
        if (body != null && !body.isBlank()) {
            rb.entity(body).type(response.getMediaType());
        }
        return new WebApplicationException(rb.build());
    }
}
