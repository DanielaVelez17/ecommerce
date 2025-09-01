package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository;

import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.UserDBO;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IUserRepository extends CrudRepository<UserDBO, Integer> {
    Optional<UserDBO> findByEmail(String email);
}
