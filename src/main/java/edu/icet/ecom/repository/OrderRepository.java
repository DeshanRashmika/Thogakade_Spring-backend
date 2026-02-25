package edu.icet.ecom.repository;

import edu.icet.ecom.model.Order;

import java.util.List;

public interface OrderRepository {
    int addOrder(Order order);
    boolean updateOrder(Order order);
    boolean deleteOrder(String id);
    List<Order> getAllOrders();
}
