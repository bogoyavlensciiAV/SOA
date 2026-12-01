package jpchs.isuApp.exception;

import jakarta.ejb.EJBException;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jpchs.isuApp.dto.ErrorDTO;
import jpchs.isuApp.dto.ErrorItem;
import jpchs.isuApp.dto.Errors;

import java.util.List;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable e) {
        e.printStackTrace();

        while (e instanceof EJBException && e.getCause() != null) {
            e = e.getCause();
        }

        if (e instanceof WebApplicationException wae) {
            return wae.getResponse();
        }

        if (e instanceof ProcessingException) {
            return error(Response.Status.SERVICE_UNAVAILABLE,
                    Errors.SERVICE_UNAVAILABLE,
                    "Study groups service is unavailable");
        }

        return error(Response.Status.INTERNAL_SERVER_ERROR,
                Errors.UPSTREAM_ERROR,
                "Internal server error");
    }

    private Response error(Response.Status status, Errors code, String message) {
        return Response.status(status)
                .type("application/json")
                .entity(new ErrorDTO(List.of(new ErrorItem(code, message))))
                .build();
    }
}