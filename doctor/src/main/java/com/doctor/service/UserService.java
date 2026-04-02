package com.doctor.service;

import com.doctor.entity.User;

public interface UserService {
    User createUser(User user);

    Long getUserIdByUsername(String username);

    boolean existsByUsername(String username);
}
