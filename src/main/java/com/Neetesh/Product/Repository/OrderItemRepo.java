package com.Neetesh.Product.Repository;

import com.Neetesh.Product.Model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepo extends JpaRepository<OrderItem,Integer> {

    List<OrderItem> findByOrderId(int orderId);

}