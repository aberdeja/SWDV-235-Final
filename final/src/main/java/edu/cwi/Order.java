package edu.cwi;

import java.math.BigDecimal;

public class Order {
    private Long id;
    private Long userId;
    private String orderNumber;
    private String description;
    private BigDecimal total;

    public Order() {
    }

    public Order(Long id, Long userId, String orderNumber, String description, BigDecimal total) {
        this.id = id;
        this.userId = userId;
        this.orderNumber = orderNumber;
        this.description = description;
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
