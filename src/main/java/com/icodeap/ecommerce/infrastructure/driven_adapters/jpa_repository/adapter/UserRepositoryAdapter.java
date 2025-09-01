package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.adapter;

import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.domain.model.user.gateway.UserRepository;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.UserDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository.IUserRepository;
import org.springframework.stereotype.Repository;

//Adaptador
@Repository
public class UserRepositoryAdapter implements UserRepository {
    private final IUserRepository userRepository;

    public UserRepositoryAdapter(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.findById(id).get().toDomain();
    }

    @Override
    public User createUser(User user) {
        UserDBO userDBO = userRepository.save(UserDBO.fromDomain(user));
        return userDBO.toDomain();
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).get().toDomain();
    }

    @Override
    public User findById(Integer id) {
        return userRepository.findById(id).get().toDomain();
    }
}
