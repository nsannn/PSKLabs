package usecases;

import entities.Restaurant;
import lombok.Getter;
import lombok.Setter;
import persistance.RestaurantDAO;

import interceptors.LoggedInvocation;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Model;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@Model
@LoggedInvocation
public class Restaurants {

    @Inject
    private RestaurantDAO restaurantDAO;

    @Getter @Setter
    private Restaurant restaurantToCreate = new Restaurant();

    @Getter
    private List<Restaurant> allRestaurants;

    @PostConstruct
    public void init() {
        loadAllRestaurants();
    }

    @Transactional
    public String createRestaurant() {
        this.restaurantDAO.persist(restaurantToCreate);
        return "index?faces-redirect=true";
    }

    private void loadAllRestaurants() {
        this.allRestaurants = restaurantDAO.loadAll();
    }
}
