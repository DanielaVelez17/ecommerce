package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository;

import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.ProductDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.UserDBO;
import org.springframework.data.repository.CrudRepository;

public interface IProductRepository extends CrudRepository<ProductDBO, Integer> {
    Iterable<ProductDBO> findByUserDBO(UserDBO userDBO);
}
