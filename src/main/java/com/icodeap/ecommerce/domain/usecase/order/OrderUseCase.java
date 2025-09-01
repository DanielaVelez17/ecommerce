package com.icodeap.ecommerce.domain.usecase.order;

import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.order.gateway.OrderRepository;

public class OrderUseCase {
    private final OrderRepository orderRepository;

    public OrderUseCase(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order){
        return orderRepository.createOrder(order);
    }

    public Iterable<Order> getOrders(){
        return orderRepository.getOrders();
    }
}
