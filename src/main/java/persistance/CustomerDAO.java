package persistance;

import entities.Customer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class CustomerDAO {

    @Inject
    private EntityManager em;

    public List<Customer> loadAll() {
        return em.createQuery("select c from Customer c", Customer.class).getResultList();
    }

    public void persist(Customer customer) {
        this.em.persist(customer);
    }

    public Customer findOne(Long id) {
        return em.find(Customer.class, id);
    }

    public Customer update(Customer customer) {
        return em.merge(customer);
    }
}
