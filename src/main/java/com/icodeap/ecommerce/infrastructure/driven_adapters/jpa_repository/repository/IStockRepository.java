package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository;

import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.ProductDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.StockDBO;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IStockRepository extends CrudRepository<StockDBO, Integer> {
    List<StockDBO> findByProductDBO(ProductDBO productDBO);

}
