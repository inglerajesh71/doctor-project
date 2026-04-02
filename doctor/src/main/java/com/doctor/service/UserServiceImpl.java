package com.doctor.service;

import com.doctor.entity.Role;
import com.doctor.entity.User;
import com.doctor.repo.RoleRepository;
import com.doctor.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public User createUser(User user) {
        // Fetch the DOCTOR role
        Role doctorRole = roleRepository.findByName("ROLE_DOCTOR")
                .orElseThrow(() -> new RuntimeException("Role not found: DOCTOR"));

        Set<Role> roles=new HashSet<Role>();

        // Add the DOCTOR role to the roles set
        roles.add(doctorRole);

        // Assign roles to the user
        user.setRoles(roles);

        // Save the user and associated UserDetails
        return userRepository.save(user);
    }



    @Override
    public Long getUserIdByUsername(String username) {
        return userRepository.findByUsername(username).get().getId();
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.findByUsername(username).isPresent();
    }
}
