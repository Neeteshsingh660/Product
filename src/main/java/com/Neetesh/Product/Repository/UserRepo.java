package com.Neetesh.Product.Repository;



import com.Neetesh.Product.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {

    User findByEmail(String email);

}