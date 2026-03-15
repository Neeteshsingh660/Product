package com.Neetesh.Product.Repository;

import com.Neetesh.Product.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order,Integer> {
}