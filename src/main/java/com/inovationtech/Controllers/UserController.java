package com.inovationtech.Controllers;

import java.util.UUID;

import com.inovationtech.Entity.UserEntity;
import com.inovationtech.Services.UserServices;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {

  private final UserServices userService;

  public UserController(UserServices userService) {
    this.userService = userService;
  }
  
  @GET
  public Response findAll(@QueryParam("page") @DefaultValue("0") Integer page,
                          @QueryParam("pageSize") @DefaultValue("10") Integer pageSize) {
    var users = userService.findAll(page, pageSize);
    return Response.ok(users).build();
  }

  @GET
  @Path("/{id}")
  public Response findById(@PathParam("id") UUID id) {
    return Response.ok(userService.findById(id)).build();
  }

  @PUT
  @Path("/{id}")
  @Transactional
  public Response updateUser(@PathParam("id") UUID id, UserEntity userEntity) {
    return Response.ok(userService.updateUser(id, userEntity)).build();
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public Response deleteUserById(@PathParam("id") UUID id) {
    userService.deleteUserById(id);
    return Response.noContent().build();
  }

  @POST
  @Transactional
  public Response createUser(UserEntity userEntity) {
    return Response.ok(userService.createUser(userEntity)).build();
  }
}
