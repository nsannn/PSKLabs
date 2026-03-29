package mybatis;

import entities.Customer;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CustomerMapper {
    int deleteByPrimaryKey(Long id);
    int insert(Customer record);
    Customer selectByPrimaryKey(Long id);
    Customer selectByPrimaryKeyWithDishes(Long id);
    List<Customer> selectAll();
    List<Customer> selectAllWithDishes();
    int updateByPrimaryKey(Customer record);
    int countCustomerDish(@Param("customerId") Long customerId, @Param("dishId") Long dishId);
    int insertCustomerDish(@Param("customerId") Long customerId, @Param("dishId") Long dishId);
    int deleteCustomerDish(@Param("customerId") Long customerId, @Param("dishId") Long dishId);
}
