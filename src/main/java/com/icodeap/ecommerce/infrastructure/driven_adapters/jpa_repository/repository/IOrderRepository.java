package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository;

import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.OrderDBO;
import org.springframework.data.repository.CrudRepository;

public interface IOrderRepository extends CrudRepository<OrderDBO, Integer> {

}
