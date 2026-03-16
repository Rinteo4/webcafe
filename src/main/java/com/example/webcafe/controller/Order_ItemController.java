package com.example.webcafe.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.webcafe.entity.Order_Item;
import com.example.webcafe.service.Order_ItemService;

@RestController
@RequestMapping("/orderIteams")
@CrossOrigin
public class Order_ItemController {
    private final Order_ItemService orderIteamService;
    public Order_ItemController(Order_ItemService orderIteamService) {
        this.orderIteamService = orderIteamService;
    }
    @GetMapping
      public List<Order_Item> getAllOrderIteams() {
          return orderIteamService.getAllOrderIteams();
      }
      @GetMapping("/{id}")
      public Order_Item getOrderIteamById(@PathVariable Long id) {
          return orderIteamService.getOrderIteamById(id);
      }
        @PostMapping 
        public Order_Item creaOrderIteam(@RequestBody Order_Item orderIteam) {
            return orderIteamService.createOrderIteam(orderIteam);
        }
        @PutMapping("/{id}")
        public Order_Item updateOrderIteam(@PathVariable Long id, @RequestBody Order_Item orderIteamDetails) {
            return orderIteamService.updateOrderIteam(id, orderIteamDetails);
        }
        @DeleteMapping("/{id}")
        public void deleteOrderIteam(@PathVariable Long id) {
            orderIteamService.deleteOrderIteam(id);
        }  
}
