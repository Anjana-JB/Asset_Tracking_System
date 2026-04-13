package com.demo.asset.tracking.system.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.asset.tracking.system.Entity.User;
import com.demo.asset.tracking.system.Repository.UserRepository;
import com.demo.asset.tracking.system.Service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
    private UserRepository userRepo;

////////////////   LOGIN   /////////////////////

@PostMapping("/login")
    public String login(@RequestBody User user) {

        User loginUser = userRepo.findByUsername(user.getUsername());

        if (loginUser != null && loginUser.getPassword().equals(user.getPassword())) {
            return "Login Successful";
        }

        return "Invalid Credentials";
    }

////////////////   LOGOUT   /////////////////////
   
    @PostMapping("/logout")
    public String logout() {
        return "Logged out successfully";
    }
   
   
}