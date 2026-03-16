package com.example.webcafe.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.webcafe.entity.Order_Iteam;
import com.example.webcafe.service.Order_IteamService;

@RestController
@RequestMapping("/orderIteams")
public class Order_IteamController {
    private final Order_IteamService orderIteamService;
    public Order_IteamController(Order_IteamService orderIteamService) {
        this.orderIteamService = orderIteamService;
    }
    @GetMapping
      public List<Order_Iteam> getAllOrderIteams() {
          return orderIteamService.getAllOrderIteams();
      }
      @GetMapping("/{id}")
      public Order_Iteam getOrderIteamById(@PathVariable Long id) {
          return orderIteamService.getOrderIteamById(id);
      }
        @PostMapping 
        public Order_Iteam creaOrderIteam(@RequestBody Order_Iteam orderIteam) {
            return orderIteamService.createOrderIteam(orderIteam);
        }
        @PutMapping("/{id}")
        public Order_Iteam updateOrderIteam(@PathVariable Long id, @RequestBody Order_Iteam orderIteamDetails) {
            return orderIteamService.updateOrderIteam(id, orderIteamDetails);
        }
        @DeleteMapping("/{id}")
        public void deleteOrderIteam(@PathVariable Long id) {
            orderIteamService.deleteOrderIteam(id);
        }  
}
