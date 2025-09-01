package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository;

import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.OrderDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.OrderProductDBO;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IOrderProductRepository extends CrudRepository<OrderProductDBO, Integer> {
    List<OrderProductDBO> findByPkOrderDBO(OrderDBO orderDBO);
}
