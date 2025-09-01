package com.icodeap.ecommerce.domain.model.user.gateway;

import com.icodeap.ecommerce.domain.model.user.User;

public interface UserRepository {
    User getUserById(Integer id);
    public User createUser(User user);
    public User findByEmail(String email);
    public User findById(Integer id);
}
