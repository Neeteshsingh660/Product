package com.Neetesh.Product.Service;

import com.Neetesh.Product.Model.Cart;
import com.Neetesh.Product.Repository.CartRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepo repo;

    public Cart addToCart(Cart cart){
        return repo.save(cart);
    }

    public List<Cart> getUserCart(int userId){
        return repo.findByUserId(userId);
    }

    public void removeFromCart(int id){
        repo.deleteById(id);
    }

}