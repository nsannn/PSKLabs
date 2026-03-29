package rest;

import entities.Restaurant;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import rest.contracts.RestaurantDTO;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
@Path("/restaurants")
public class RestaurantsController {

    @Inject
    private EntityManager em;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<RestaurantDTO> getRestaurants() {
        List<Restaurant> restaurants = em.createQuery("select r from Restaurant r", Restaurant.class).getResultList();
        return restaurants.stream().map(r -> {
            RestaurantDTO dto = new RestaurantDTO();
            dto.setName(r.getName());
            return dto;
        }).collect(Collectors.toList());
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getById(@PathParam("id") Long id) {
        Restaurant restaurant = em.find(Restaurant.class, id);
        if (restaurant == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        RestaurantDTO dto = new RestaurantDTO();
        dto.setName(restaurant.getName());
        return Response.ok(dto).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response create(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(restaurantDTO.getName());
        em.persist(restaurant);
        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response update(@PathParam("id") Long id, RestaurantDTO restaurantDTO) {
        Restaurant restaurant = em.find(Restaurant.class, id);
        if (restaurant == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        restaurant.setName(restaurantDTO.getName());
        em.merge(restaurant);
        return Response.ok().build();
    }
}
