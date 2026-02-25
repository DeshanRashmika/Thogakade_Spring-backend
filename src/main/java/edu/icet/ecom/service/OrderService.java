package edu.icet.ecom.service;
import edu.icet.ecom.model.Order;

import java.util.List;

public interface OrderService {
    int addOrder(Order order);
    boolean updateOrder(Order order);
    boolean deleteOrder();
    List<Order> getAll();
}
