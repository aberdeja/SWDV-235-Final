package edu.cwi.data;

import org.apache.ibatis.annotations.*;

import edu.cwi.Order;

public interface OrderMapper {
    @Select("SELECT order_id AS id, user_id AS userId, total_amount AS total FROM orders WHERE order_id = #{id}")
    Order getOrder(Long id);

    @Insert("INSERT INTO orders (user_id, total_amount) VALUES (#{userId}, #{total})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "order_id")
    int insert(Order order);

    @Select("SELECT order_id AS id, user_id AS userId, total_amount AS total FROM orders WHERE user_id = #{userId}")
    java.util.List<Order> getUserOrders(Long userId);

    @Update("UPDATE orders SET total_amount = (SELECT COALESCE(SUM(total), 0) FROM order_items WHERE order_id = #{orderId}) WHERE order_id = #{orderId}")
    int recalculateOrderTotal(Long orderId);
}