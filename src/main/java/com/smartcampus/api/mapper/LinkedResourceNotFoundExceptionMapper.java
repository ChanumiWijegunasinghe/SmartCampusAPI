package com.smartcampus.api.mapper;

import com.smartcampus.api.exception.LinkedResourceNotFoundException;
import com.smartcampus.api.model.ApiError;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

// Registers this class automatically as an exception handler
@Provider
public class LinkedResourceNotFoundExceptionMapper implements ExceptionMapper<LinkedResourceNotFoundException> {
    @Override
    public Response toResponse(LinkedResourceNotFoundException ex) {

        // Return HTTP 422 (Unprocessable Entity) with JSON error message
        return Response.status(422)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ApiError(ex.getMessage()))
                .build();
    }
}