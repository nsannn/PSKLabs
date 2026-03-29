package persistance;

import entities.Restaurant;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class RestaurantDAO {

    @Inject
    private EntityManager em;

    public List<Restaurant> loadAll() {
        return em.createQuery("select r from Restaurant r", Restaurant.class).getResultList();
    }

    public void persist(Restaurant restaurant) {
        this.em.persist(restaurant);
    }

    public Restaurant findOne(Long id) {
        return em.find(Restaurant.class, id);
    }

    public Restaurant update(Restaurant restaurant) {
        return em.merge(restaurant);
    }
}
