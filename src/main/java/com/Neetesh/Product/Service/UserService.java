package com.Neetesh.Product.Service;


import com.Neetesh.Product.Model.User;
import com.Neetesh.Product.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public User register(User user) {
        user.setRole("USER");
        return repo.save(user);
    }

    public User login(String email, String password) {

        User user = repo.findByEmail(email);

        if(user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}