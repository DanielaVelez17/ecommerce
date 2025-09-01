package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.adapter;

import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.orderProduct.OrderProduct;
import com.icodeap.ecommerce.domain.model.orderProduct.gateway.OrderProductRepository;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.OrderDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.OrderProductDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository.IOrderProductRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

//Adaptador
@Repository
public class OrderProductRepositoryAdapter implements OrderProductRepository {

    private final IOrderProductRepository orderProductRepository;

    public OrderProductRepositoryAdapter(IOrderProductRepository orderProductRepository) {
        this.orderProductRepository = orderProductRepository;
    }

    @Override
    public OrderProduct create(OrderProduct orderProduct) {
        OrderProductDBO orderProductDBO = orderProductRepository.save(OrderProductDBO.fromDomain(orderProduct));
        return orderProductDBO.toDomain();
    }

    @Override
    public Iterable<OrderProduct> getOrderProducts() {
        List<OrderProduct> orderProducts = new ArrayList<>();
        orderProductRepository.findAll().forEach(dbo -> orderProducts.add(dbo.toDomain()));
        return orderProducts;
    }

    @Override
    public List<OrderProduct> getOrdersProductsByOrder(Order order) {
        OrderDBO orderDBO = OrderDBO.fromDomain(order);
        List<OrderProduct> orderProducts = new ArrayList<>();
        orderProductRepository.findByPkOrderDBO(orderDBO).forEach(dbo -> orderProducts.add(dbo.toDomain()));
        return orderProducts;
    }
}
