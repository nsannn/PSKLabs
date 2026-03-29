package mybatis;

import entities.Dish;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DishMapper {
    int deleteByPrimaryKey(Long id);
    int insert(Dish record);
    Dish selectByPrimaryKey(Long id);
    List<Dish> selectAll();
    int updateByPrimaryKey(Dish record);
    List<Dish> selectByRestaurant(Long restaurantId);
}
