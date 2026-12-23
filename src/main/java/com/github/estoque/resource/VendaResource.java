package com.github.estoque.resource;

import com.github.estoque.dto.VendaRequest;
import com.github.estoque.dto.filters.VendaFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.service.VendaService;
import io.quarkus.security.Authenticated;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import lombok.AllArgsConstructor;

@Path("/venda")
//@Authenticated
@AllArgsConstructor
public class VendaResource {

    private final VendaService vendaService;

    @GET
//    @RolesAllowed({"admin", "user"})
    public Response findByFilters(@BeanParam VendaFilter filters, @BeanParam PageRequest pageRequest) {
        return Response.ok(vendaService.findByFilters(filters, pageRequest)).build();
    }

    @GET
    @Path("/{id}")
//    @RolesAllowed({"admin", "user"})
    public Response findById(@PathParam("id") Long id) {
        var venda = vendaService.findById(id);
        return Response.ok(venda).build();
    }

    @POST
//    @RolesAllowed({"admin", "user"})
    public Response save(@Context UriInfo uriInfo, @Valid VendaRequest venda) {
        var response = vendaService.save(venda);
        var location = uriInfo.getAbsolutePathBuilder().path(response.id().toString()).build();
        return Response.created(location).entity(response).build();
    }

}
