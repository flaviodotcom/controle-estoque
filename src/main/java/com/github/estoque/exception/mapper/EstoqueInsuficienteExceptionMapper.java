package com.github.estoque.exception.mapper;

import com.github.estoque.exception.EstoqueInsuficienteException;
import com.github.estoque.exception.message.ModelMessage;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class EstoqueInsuficienteExceptionMapper implements ExceptionMapper<EstoqueInsuficienteException> {

    private final int status = Response.Status.CONFLICT.getStatusCode();

    public Response toResponse(EstoqueInsuficienteException exception) {
        ModelMessage errorMessage = new ModelMessage("Ops... Ocorreu um erro!",
                exception.getMessage(),
                status);

        return Response
                .status(status)
                .entity(errorMessage)
                .build();
    }
}
