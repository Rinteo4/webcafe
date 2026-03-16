package com.example.webcafe.service;
import java.util.List;
import com.example.webcafe.entity.Order;
import com.example.webcafe.repository.OrderRepository;

public class OrderService {
    private final OrderRepository oderRepository;
    public OrderService(OrderRepository oderRepository) {
        this.oderRepository = oderRepository;
    }
    public List<Order> getAllOders() {
        return oderRepository.findAll();
    }
    public Order getOderById(Long id) {
        return oderRepository.findById(id).orElse(null);
    }   
    public Order createOder(Order oder) {
        return oderRepository.save(oder);
    }
    public Order updateOder(Long id, Order oderDetails) {
        Order existing = oderRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUserId(oderDetails.getUserId());
            existing.setTotalPrice(oderDetails.getTotalPrice());
            existing.setStatus(oderDetails.getStatus());
            existing.setItems(oderDetails.getItems());
            return oderRepository.save(existing);
        }
        return null;
    }
    public void deleteOder(Long id) {
        oderRepository.deleteById(id);
    }
}
