package mybatis;

import entities.Restaurant;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RestaurantMapper {
    int deleteByPrimaryKey(Long id);
    int insert(Restaurant record);
    Restaurant selectByPrimaryKey(Long id);
    List<Restaurant> selectAll();
    int updateByPrimaryKey(Restaurant record);
}
