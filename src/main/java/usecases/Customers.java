package usecases;

import entities.Customer;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Model;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;
import persistance.CustomerDAO;

import java.util.List;

@Model
public class Customers {

    @Inject
    private CustomerDAO customerDAO;

    @Getter @Setter
    private Customer customerToCreate = new Customer();

    @Getter
    private List<Customer> allCustomers;

    @PostConstruct
    public void init() {
        loadAllCustomers();
    }

    @Transactional
    public String createCustomer() {
        this.customerDAO.persist(customerToCreate);
        return "customers?faces-redirect=true";
    }

    private void loadAllCustomers() {
        this.allCustomers = customerDAO.loadAll();
    }
}
