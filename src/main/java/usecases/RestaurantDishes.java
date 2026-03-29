package usecases;

import entities.Dish;
import entities.Restaurant;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Model;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;
import persistance.DishDAO;
import persistance.RestaurantDAO;

import java.util.Map;

@Model
public class RestaurantDishes {

    @Inject
    private RestaurantDAO restaurantDAO;

    @Inject
    private DishDAO dishDAO;

    @Getter @Setter
    private Restaurant restaurant;

    @Getter @Setter
    private Dish dishToCreate = new Dish();

    @PostConstruct
    public void init() {
        Map<String, String> requestParamMap = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String restaurantId = requestParamMap.get("restaurantId");
        if (restaurantId != null) {
            this.restaurant = restaurantDAO.findOne(Long.parseLong(restaurantId));
        }
    }

    @Transactional
    public String createDish() {
        if (!dishDAO.findByNameAndRestaurant(dishToCreate.getName(), this.restaurant).isEmpty()) {
            return "dishes?faces-redirect=true&restaurantId=" + this.restaurant.getId() + "&error=duplicate";
        }
        dishToCreate.setRestaurant(this.restaurant);
        dishDAO.persist(dishToCreate);
        return "dishes?faces-redirect=true&restaurantId=" + this.restaurant.getId();
    }
}
