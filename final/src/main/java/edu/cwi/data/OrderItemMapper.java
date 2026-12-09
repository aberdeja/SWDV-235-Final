package edu.cwi.data;

import org.apache.ibatis.annotations.*;

import edu.cwi.OrderItem;

public interface OrderItemMapper {
    @Insert("INSERT INTO order_items (order_id, item_name, item_description, item_price, quantity, total) VALUES (#{orderId}, #{name}, '', #{price}, #{quantity}, #{price} * #{quantity})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "order_item_id")
    int insert(OrderItem orderItem);

    @Select("SELECT order_item_id AS id, order_id AS orderId, item_name AS name, quantity, item_price AS price FROM order_items WHERE order_item_id = #{id}")
    OrderItem getById(Long id);

    @Select("SELECT order_item_id AS id, order_id AS orderId, item_name AS name, quantity, item_price AS price FROM order_items WHERE order_id = #{orderId}")
    java.util.List<OrderItem> getOrderItems(Long orderId);

    @Delete("DELETE FROM order_items WHERE order_item_id = #{id}")
    int delete(Long id);
}