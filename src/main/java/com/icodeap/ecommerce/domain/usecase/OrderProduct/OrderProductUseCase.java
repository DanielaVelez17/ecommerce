package com.icodeap.ecommerce.domain.usecase.OrderProduct;

import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.orderProduct.OrderProduct;
import com.icodeap.ecommerce.domain.model.orderProduct.gateway.OrderProductRepository;

import java.util.List;

public class OrderProductUseCase {
    private final OrderProductRepository orderProductRepository;

    public OrderProductUseCase(OrderProductRepository orderProductRepository) {
        this.orderProductRepository = orderProductRepository;
    }

    public OrderProduct create(OrderProduct orderProduct){
        return orderProductRepository.create(orderProduct);
    }

    public Iterable<OrderProduct> getOrderProduct(){
        return orderProductRepository.getOrderProducts();
    }

    public List<OrderProduct> getOrderProductsByOrder(Order order){
        return orderProductRepository.getOrdersProductsByOrder(order);
    }
}
