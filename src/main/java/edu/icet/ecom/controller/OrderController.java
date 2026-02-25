package edu.icet.ecom.controller;


import edu.icet.ecom.model.Order;
import edu.icet.ecom.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
@CrossOrigin

public class OrderController {
    final private OrderService orderService;

    @GetMapping("/all")
    public List<Order> getAllOrders() {
    return orderService.getAll();
    }
    @PostMapping("/add")
    public int addOrder(@RequestBody Order order) {
        return orderService.addOrder(order);
    }
    @PutMapping("/update")
    public boolean updateOrder(@RequestBody Order order) {
        return orderService.updateOrder(order);
    }
    @DeleteMapping("/delete")
    public boolean deleteOrder() {
        return orderService.deleteOrder();
    }
}
