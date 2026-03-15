package com.Neetesh.Product.Controller;

import com.Neetesh.Product.Model.Cart;
import com.Neetesh.Product.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    @Autowired
    private CartService service;

    @PostMapping("/add")
    public Cart addToCart(@RequestBody Cart cart){
        return service.addToCart(cart);
    }

    @GetMapping("/user/{userId}")
    public List<Cart> getUserCart(@PathVariable int userId){
        return service.getUserCart(userId);
    }

    @DeleteMapping("/{id}")
    public String removeFromCart(@PathVariable int id){
        service.removeFromCart(id);
        return "Removed from cart";
    }

}