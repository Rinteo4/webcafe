package com.example.webcafe.service;
import com.example.webcafe.entity.Order_Item;
import com.example.webcafe.repository.Order_ItemRepository;
import java.util.List;
public class Order_ItemService {
private final Order_ItemRepository orderIteamRepository;

    public Order_ItemService(Order_ItemRepository orderIteamRepository) {
        this.orderIteamRepository = orderIteamRepository;
    }
    public List<Order_Item> getAllOrderIteams() {
        return orderIteamRepository.findAll();
    }
    public Order_Item getOrderIteamById(Long id) {
        return orderIteamRepository.findById(id).orElse(null);
    }
    public Order_Item createOrderIteam(Order_Item orderIteam) {
        return orderIteamRepository.save(orderIteam);
    }
    public Order_Item updateOrderIteam(Long id, Order_Item orderIteamDetails) {
        Order_Item existing = orderIteamRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setOrder(orderIteamDetails.getOrder());
            existing.setProductId(orderIteamDetails.getProductId());
            existing.setQuantity(orderIteamDetails.getQuantity());
            existing.setPrice(orderIteamDetails.getPrice());
            return orderIteamRepository.save(existing);
        }
        return null;
    }
    public void deleteOrderIteam(Long id) {
        orderIteamRepository.deleteById(id);
    }
}
