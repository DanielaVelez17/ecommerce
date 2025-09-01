package com.icodeap.ecommerce.domain.model.order.gateway;

import com.icodeap.ecommerce.domain.model.order.Order;

public interface OrderRepository {
    public Order createOrder(Order order);
    public Iterable<Order> getOrders();
}
