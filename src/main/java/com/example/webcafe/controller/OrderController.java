package com.example.webcafe.controller;

import java.util.List;
import com.example.webcafe.entity.Order;
import com.example.webcafe.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService oderService) {
        this.orderService = oderService;
    }

    @GetMapping
    public List<Order> getAllOders() {
        return orderService.getAllOders();
    }

    @GetMapping("/{id}")
    public Order getOderById(@PathVariable Long id) {
        return orderService.getOderById(id);
    }

    @PostMapping
    public Order createOder(@RequestBody Order oder) {
        return orderService.createOder(oder);
    }

    @PutMapping("/{id}")
    public Order updateOder(@PathVariable Long id, @RequestBody Order oderDetails) {
        return orderService.updateOder(id, oderDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteOder(@PathVariable Long id) {
        orderService.deleteOder(id);
    }

}