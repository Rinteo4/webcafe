package com.example.webcafe.service;
import com.example.webcafe.entity.Order_Iteam;
import com.example.webcafe.repository.Order_IteamRepository;
import java.util.List;
public class Order_IteamService {
private final Order_IteamRepository orderIteamRepository;

    public Order_IteamService(Order_IteamRepository orderIteamRepository) {
        this.orderIteamRepository = orderIteamRepository;
    }
    public List<Order_Iteam> getAllOrderIteams() {
        return orderIteamRepository.findAll();
    }
    public Order_Iteam getOrderIteamById(Long id) {
        return orderIteamRepository.findById(id).orElse(null);
    }
    public Order_Iteam createOrderIteam(Order_Iteam orderIteam) {
        return orderIteamRepository.save(orderIteam);
    }
    public Order_Iteam updateOrderIteam(Long id, Order_Iteam orderIteamDetails) {
        Order_Iteam existing = orderIteamRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setOderId(orderIteamDetails.getOderId());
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
