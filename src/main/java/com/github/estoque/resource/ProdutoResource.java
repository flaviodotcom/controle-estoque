package com.github.estoque.resource;

import com.github.estoque.dto.ProdutoRequest;
import com.github.estoque.dto.filters.ProdutoFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.service.ProdutoService;
import io.quarkus.security.Authenticated;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import lombok.AllArgsConstructor;

@Path("/estoque")
@Authenticated
@AllArgsConstructor
public class ProdutoResource {

    private final ProdutoService produtoService;

    @GET
    @RolesAllowed({"admin", "user"})
    public Response findByFilters(@BeanParam ProdutoFilter filters, @BeanParam PageRequest pageRequest) {
        var produtos = produtoService.findByFilters(filters, pageRequest);
        return Response.ok().entity(produtos).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"admin", "user"})
    public Response findById(@PathParam("id") Long id) {
        var produtos = produtoService.findById(id);
        return Response.ok().entity(produtos).build();
    }

    @POST
    @RolesAllowed("admin")
    public Response save(@Context UriInfo uriInfo, @Valid ProdutoRequest produtoDTO) {
        var response = produtoService.save(produtoDTO);
        var location = uriInfo.getAbsolutePathBuilder().path(response.id().toString()).build();
        return Response.created(location).entity(response).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response update(@PathParam("id") Long id, @Valid ProdutoRequest produto) {
        produtoService.update(id, produto);
        return Response.noContent().build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response delete(@PathParam("id") Long id) {
        produtoService.delete(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/vencimento")
    @RolesAllowed({"admin", "user"})
    public Response produtosPertoDoVencimento() {
        var produtos = produtoService.vencimentoChegando();
        return Response.ok().entity(produtos).build();
    }

    @GET
    @Path("/vencidos")
    @RolesAllowed({"admin", "user"})
    public Response produtosVencidos() {
        var produtos = produtoService.produtosVencidos();
        return Response.ok().entity(produtos).build();
    }
}
