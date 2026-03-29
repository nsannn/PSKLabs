package usecases;

import entities.Customer;
import entities.Dish;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Model;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;
import persistance.CustomerDAO;
import persistance.DishDAO;

import java.util.List;
import java.util.Map;

@Model
public class CustomerDishes {

    @Inject
    private CustomerDAO customerDAO;

    @Inject
    private DishDAO dishDAO;

    @Getter @Setter
    private Customer customer;

    @Getter @Setter
    private List<Dish> allDishes;

    @Getter @Setter
    private Long dishIdToAdd;

    @PostConstruct
    public void init() {
        Map<String, String> requestParamMap = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String customerId = requestParamMap.get("customerId");
        if (customerId != null) {
            this.customer = customerDAO.findOne(Long.parseLong(customerId));
            this.allDishes = dishDAO.loadAll();
        }
    }

    @Transactional
    public String addDishToCustomer() {
        Dish dish = dishDAO.findOne(dishIdToAdd);
        if (!customer.getDishes().contains(dish)) {
            customer.getDishes().add(dish);
            customerDAO.update(customer);
        }
        return "customerDishes?faces-redirect=true&customerId=" + this.customer.getId();
    }

    @Transactional
    public String removeDishFromCustomer(Long dishId) {
        if (customer == null || dishId == null) {
            return "customers?faces-redirect=true";
        }

        Dish dish = dishDAO.findOne(dishId);
        if (dish != null && customer.getDishes().contains(dish)) {
            customer.getDishes().remove(dish);
            customerDAO.update(customer);
        }

        return "customerDishes?faces-redirect=true&customerId=" + this.customer.getId();
    }
}
