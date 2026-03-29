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
import mybatis.CustomerMapper;
import mybatis.DishMapper;

import java.util.List;
import java.util.Map;

@Model
public class CustomerDishesMyBatis {

    @Inject
    private CustomerMapper customerMapper;

    @Inject
    private DishMapper dishMapper;

    @Getter
    private Customer customer;

    @Getter
    private List<Dish> allDishes;

    @Getter @Setter
    private Long dishIdToAdd;

    @PostConstruct
    public void init() {
        Map<String, String> requestParamMap = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String customerId = requestParamMap.get("customerId");
        if (customerId != null) {
            Long id = Long.parseLong(customerId);
            this.customer = customerMapper.selectByPrimaryKeyWithDishes(id);
            this.allDishes = dishMapper.selectAll();
        }
    }

    @Transactional
    public String addDishToCustomer() {
        if (customer == null || dishIdToAdd == null) {
            return "/mybatis/customers?faces-redirect=true";
        }

        if (customerMapper.countCustomerDish(customer.getId(), dishIdToAdd) == 0) {
            customerMapper.insertCustomerDish(customer.getId(), dishIdToAdd);
        }

        return "/mybatis/customerDishes?faces-redirect=true&customerId=" + customer.getId();
    }

    @Transactional
    public String removeDishFromCustomer(Long dishId) {
        if (customer == null || dishId == null) {
            return "/mybatis/customers?faces-redirect=true";
        }

        customerMapper.deleteCustomerDish(customer.getId(), dishId);
        return "/mybatis/customerDishes?faces-redirect=true&customerId=" + customer.getId();
    }
}

