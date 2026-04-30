package com.smartcampus.api.mapper;

import com.smartcampus.api.model.ApiError;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {
    @Override
    public Response toResponse(Throwable ex) {

        // If the exception is a WebApplicationException use its existing HTTP status code
        if (ex instanceof WebApplicationException webEx) {
            return Response.status(webEx.getResponse().getStatus())
                    .type(MediaType.APPLICATION_JSON)
                    .entity(new ApiError(ex.getMessage())) // return error message as JSON
                    .build();
        }

        // For all other unexpected exceptions return a generic 500 Internal Server Error response
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ApiError("An unexpected internal server error occurred."))
                .build();
    }
}