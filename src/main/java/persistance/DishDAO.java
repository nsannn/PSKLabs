package persistance;

import entities.Dish;
import entities.Restaurant;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class DishDAO {

    @Inject
    private EntityManager em;

    public List<Dish> loadAll() {
        return em.createQuery("select d from Dish d", Dish.class).getResultList();
    }

    public void persist(Dish dish) {
        this.em.persist(dish);
    }

    public Dish findOne(Long id) {
        return em.find(Dish.class, id);
    }

    public List<Dish> findByNameAndRestaurant(String name, Restaurant restaurant) {
        return em.createQuery("select d from Dish d where d.name = :name and d.restaurant = :restaurant", Dish.class)
                .setParameter("name", name)
                .setParameter("restaurant", restaurant)
                .getResultList();
    }

    public Dish update(Dish dish) {
        return em.merge(dish);
    }
}
