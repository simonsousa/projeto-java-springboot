package com.unifor.projeto.services;

import com.unifor.projeto.models.User;
import com.unifor.projeto.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }
}
