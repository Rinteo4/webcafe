package com.example.webcafe.repository;
import com.example.webcafe.entity.Order_Item;
import org.springframework.data.jpa.repository.JpaRepository;
public interface Order_ItemRepository extends JpaRepository<Order_Item, Long> {
    
}
