package com.icodeap.ecommerce.domain.model.orderProduct;

import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.product.Product;

import java.math.BigDecimal;

public class OrderProduct {
    private Product product;
    private Integer quantity;
    private Order order;

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public OrderProduct(Product product, Integer quantity, Order order) {
        this.product = product;
        this.quantity = quantity;
        this.order = order;
    }

    public BigDecimal getTotalPrice(){
        return this.product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
