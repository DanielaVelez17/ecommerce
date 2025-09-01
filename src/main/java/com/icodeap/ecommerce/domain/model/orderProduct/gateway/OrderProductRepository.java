package com.icodeap.ecommerce.domain.model.orderProduct.gateway;


import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.orderProduct.OrderProduct;

import java.util.List;

public interface OrderProductRepository {
    public OrderProduct create(OrderProduct orderProduct);
    public Iterable<OrderProduct> getOrderProducts();
    public List<OrderProduct> getOrdersProductsByOrder(Order order);
}
