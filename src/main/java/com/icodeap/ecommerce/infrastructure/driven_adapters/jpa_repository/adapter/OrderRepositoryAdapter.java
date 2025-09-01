package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.adapter;

import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.order.gateway.OrderRepository;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.OrderDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository.IOrderRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

//Adaptador
@Repository
public class OrderRepositoryAdapter implements OrderRepository {

    private final IOrderRepository orderRepository;

    public OrderRepositoryAdapter(IOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(Order order) {
        OrderDBO orderDBO = orderRepository.save(OrderDBO.fromDomain(order));
        return orderDBO.toDomain();
    }

    @Override
    public Iterable<Order> getOrders() {
        List<Order> orders = new ArrayList<>();
        orderRepository.findAll().forEach(dbo -> orders.add(dbo.toDomain()));
        return orders;
    }
}
