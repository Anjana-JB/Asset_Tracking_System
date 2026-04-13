package com.demo.asset.tracking.system.Service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.demo.asset.tracking.system.Entity.User;
import com.demo.asset.tracking.system.Repository.UserRepository;

@Service
public class UserService {

	@Autowired
    private UserRepository repo;

    public User save(User user) {
        return repo.save(user);
    }

    public String login(User user) {
        User existing = repo.findByUsername(user.getUsername());

        if (existing == null) return "User not found";

        if (!existing.getPassword().equals(user.getPassword()))
            return "Invalid password";

        return "Login successful";
    }
}