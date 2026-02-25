package edu.icet.ecom.service.impl;

import edu.icet.ecom.model.Order;
import edu.icet.ecom.repository.OrderRepository;
import edu.icet.ecom.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor

public class OrderServiceImpl implements OrderService {

    final private OrderRepository orderRepository;
    @Override
    public int addOrder(Order order) {
        return orderRepository.addOrder(order);
    }

    @Override
    public boolean updateOrder(Order order) {
        return orderRepository.updateOrder(order);
    }

    @Override
    public boolean deleteOrder() {
        return orderRepository.deleteOrder("1");
    }

    @Override
    public List<Order> getAll() {
        return orderRepository.getAllOrders();
    }
}
