package com.icodeap.ecommerce.domain.usecase.user;

import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.domain.model.user.gateway.UserRepository;

public class UserUseCase {

    private final UserRepository userRepository;

    public UserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user){
        return userRepository.createUser(user);
    }

    public User findByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public User findById(Integer id){
        return userRepository.findById(id);
    }
}
