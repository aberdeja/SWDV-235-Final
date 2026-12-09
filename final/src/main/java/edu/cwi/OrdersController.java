package edu.cwi;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import edu.cwi.data.OrderItemMapper;
import edu.cwi.data.OrderMapper;
import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import io.javalin.http.Context;

public class OrdersController {
    private final UserMapper userMapper;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    public OrdersController(UserMapper userMapper, OrderMapper orderMapper, OrderItemMapper orderItemMapper) {
        this.userMapper = userMapper;
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
    }

    public void getOrders(Context ctx) {
        Object cookieUserId = ctx.cookieStore().get("userId");
        if (cookieUserId == null) {
            cookieUserId = ctx.cookieStore().get("user-id");
        }

        if (cookieUserId == null) {
            ctx.redirect("/unauthorized.html");
            return;
        }

        try {
            Long userId = Long.valueOf(String.valueOf(cookieUserId));
            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.redirect("/unauthorized.html");
                return;
            }

            String resourceId = ctx.formParam("resourceId");
            if (resourceId == null || resourceId.isBlank()) {
                resourceId = ctx.formParam("orderId");
            }
            if (resourceId == null || resourceId.isBlank()) {
                try {
                    resourceId = ctx.pathParam("resourceId");
                } catch (RuntimeException ignored) {
                    resourceId = null;
                }
            }

            if (resourceId != null && !resourceId.isBlank()) {
                Long orderId = Long.valueOf(resourceId);
                Order order = orderMapper.getOrder(orderId);

                if (order == null || !userId.equals(order.getUserId())) {
                    ctx.redirect("/unauthorized.html");
                    return;
                }

                List<OrderItem> orderItems = java.util.Collections.emptyList();
                try {
                    orderItems = orderItemMapper.getOrderItems(order.getId());
                } catch (RuntimeException ignored) {
                    orderItems = java.util.Collections.emptyList();
                }

                ctx.render("order-detail.jte", Map.of(
                        "user", user,
                        "order", order,
                        "orderItems", orderItems
                ));
                return;
            }

            List<Order> orders = orderMapper.getUserOrders(userId);
            ctx.render("orders.jte", Map.of("user", user, "orders", orders));
        } catch (NumberFormatException e) {
            ctx.redirect("/unauthorized.html");
        }
    }

    public void createOrder(Context ctx) {
        Object cookieUserId = ctx.cookieStore().get("userId");
        if (cookieUserId == null) {
            cookieUserId = ctx.cookieStore().get("user-id");
        }

        if (cookieUserId == null) {
            ctx.redirect("/unauthorized.html");
            return;
        }

        try {
            Long userId = Long.valueOf(String.valueOf(cookieUserId));
            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.redirect("/unauthorized.html");
                return;
            }

            String orderNumber = ctx.formParam("orderNumber");
            String description = ctx.formParam("description");
            String totalText = ctx.formParam("total");

            if (orderNumber == null || orderNumber.isBlank()
                    || description == null || description.isBlank()
                    || totalText == null || totalText.isBlank()) {
                ctx.status(400).html("Order number, description, and total are required");
                return;
            }

            BigDecimal total;
            try {
                total = new BigDecimal(totalText);
            } catch (NumberFormatException e) {
                ctx.status(400).html("Total must be a valid number");
                return;
            }

            Order submittedOrder = new Order();
            submittedOrder.setUserId(userId);
            submittedOrder.setOrderNumber(orderNumber);
            submittedOrder.setDescription(description);
            submittedOrder.setTotal(total);

            try {
                orderMapper.insert(submittedOrder);
            } catch (RuntimeException e) {
                Throwable cause = e.getCause() == null ? e : e.getCause();
                ctx.status(500).html("Order insert failed: " + cause.getMessage());
                return;
            }

            ctx.render("order-created.jte", Map.of("user", user, "order", submittedOrder));
        } catch (NumberFormatException e) {
            ctx.redirect("/unauthorized.html");
        }
    }

    public void createOrderItem(Context ctx) {
        Object cookieUserId = ctx.cookieStore().get("userId");
        if (cookieUserId == null) {
            cookieUserId = ctx.cookieStore().get("user-id");
        }

        if (cookieUserId == null) {
            ctx.redirect("/unauthorized.html");
            return;
        }

        try {
            Long userId = Long.valueOf(String.valueOf(cookieUserId));
            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.redirect("/unauthorized.html");
                return;
            }

            String orderIdText = ctx.formParam("orderId");
            if (orderIdText == null || orderIdText.isBlank()) {
                try {
                    orderIdText = ctx.pathParam("resourceId");
                } catch (RuntimeException ignored) {
                    orderIdText = null;
                }
            }

            String name = ctx.formParam("name");
            String quantityText = ctx.formParam("quantity");
            String priceText = ctx.formParam("price");

            if (orderIdText == null || orderIdText.isBlank()
                    || name == null || name.isBlank()
                    || quantityText == null || quantityText.isBlank()
                    || priceText == null || priceText.isBlank()) {
                ctx.status(400).html("Order ID, name, quantity, and price are required");
                return;
            }

            Long orderId = Long.valueOf(orderIdText);
            Order order = orderMapper.getOrder(orderId);

            if (order == null || !userId.equals(order.getUserId())) {
                ctx.redirect("/unauthorized.html");
                return;
            }

            Integer quantity = Integer.valueOf(quantityText);
            BigDecimal price = new BigDecimal(priceText);

            if (quantity <= 0) {
                ctx.status(400).html("Quantity must be greater than zero");
                return;
            }

            OrderItem submittedItem = new OrderItem();
            submittedItem.setOrderId(orderId);
            submittedItem.setName(name);
            submittedItem.setQuantity(quantity);
            submittedItem.setPrice(price);

            int createdItemRows = orderItemMapper.insert(submittedItem);
            if (createdItemRows == 0) {
                ctx.status(500).html("Unable to create order item");
                return;
            }

            orderMapper.recalculateOrderTotal(submittedItem.getOrderId());
            ctx.redirect("/orders/" + submittedItem.getOrderId());
        } catch (NumberFormatException e) {
            ctx.status(400).html("Order ID, quantity, and price must be valid numbers");
        }
    }

    public void deleteOrderItem(Context ctx) {
        Object cookieUserId = ctx.cookieStore().get("userId");
        if (cookieUserId == null) {
            cookieUserId = ctx.cookieStore().get("user-id");
        }

        if (cookieUserId == null) {
            ctx.redirect("/unauthorized.html");
            return;
        }

        try {
            Long userId = Long.valueOf(String.valueOf(cookieUserId));
            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.redirect("/unauthorized.html");
                return;
            }

            Long itemId = Long.valueOf(ctx.pathParam("id"));
            OrderItem item = orderItemMapper.getById(itemId);

            if (item == null) {
                ctx.status(404).html("Order item not found");
                return;
            }

            Order order = orderMapper.getOrder(item.getOrderId());
            if (order == null || !userId.equals(order.getUserId())) {
                ctx.redirect("/unauthorized.html");
                return;
            }

            try {
                int deletedRows = orderItemMapper.delete(itemId);
                if (deletedRows == 0) {
                    ctx.status(404).json(java.util.Map.of("error", "Order item not found"));
                    return;
                }

                orderMapper.recalculateOrderTotal(order.getId());
                ctx.status(200).json(java.util.Map.of("deleted", true, "orderId", order.getId()));
            } catch (RuntimeException e) {
                Throwable cause = e.getCause() == null ? e : e.getCause();
                ctx.status(500).html("Failed to delete item: " + cause.getMessage());
            }
        } catch (NumberFormatException e) {
            ctx.status(400).html("Order item ID must be a valid number");
        }
    }
}
