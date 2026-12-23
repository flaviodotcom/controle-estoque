//package com.github.estoque.resource;
//
//import jakarta.annotation.security.RolesAllowed;
//import jakarta.ws.rs.GET;
//import jakarta.ws.rs.Path;
//import lombok.RequiredArgsConstructor;
//import org.eclipse.microprofile.config.inject.ConfigProperty;
//import org.keycloak.admin.client.Keycloak;
//import org.keycloak.representations.idm.RoleRepresentation;
//import org.keycloak.representations.idm.UserRepresentation;
//
//import java.util.List;
//
//@Path("/admin")
//@RolesAllowed("admin")
//@RequiredArgsConstructor
//public class UserManagementResource {
//
//    @ConfigProperty(name = "quarkus.keycloak.admin-client.realm")
//    String realm;
//
//    private final Keycloak keycloak;
//
//    @GET
//    @Path("/roles")
//    public List<RoleRepresentation> getRoles() {
//        return keycloak.realm(realm).roles().list();
//    }
//
//    @GET
//    @Path("/users")
//    public List<UserRepresentation> getUsers() {
//        return keycloak.realm(realm).users().list();
//    }
//}
