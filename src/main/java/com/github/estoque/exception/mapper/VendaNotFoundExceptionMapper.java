package com.github.estoque.exception.mapper;

import com.github.estoque.exception.ProdutoNotFoundException;
import com.github.estoque.exception.message.ModelMessage;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class VendaNotFoundExceptionMapper implements ExceptionMapper<ProdutoNotFoundException> {

    final int status = Response.Status.NOT_FOUND.getStatusCode();

    public Response toResponse(ProdutoNotFoundException exception) {
        ModelMessage errorMessage = new ModelMessage("Venda não encontrada.",
                exception.getMessage(),
                status);

        return Response
                .status(status)
                .entity(errorMessage)
                .build();
    }
}
