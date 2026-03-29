package usecases;

import entities.Customer;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Model;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;
import mybatis.CustomerMapper;

import java.util.List;

@Model
public class CustomersMyBatis {

    @Inject
    private CustomerMapper customerMapper;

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
        customerMapper.insert(customerToCreate);
        return "/mybatis/customers?faces-redirect=true";
    }

    private void loadAllCustomers() {
        this.allCustomers = customerMapper.selectAll();
    }
}
