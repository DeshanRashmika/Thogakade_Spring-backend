package edu.icet.ecom.repository.impl;
import edu.icet.ecom.model.Order;
import edu.icet.ecom.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {

    final private JdbcTemplate jdbcTemplate;

    @Override
    public int addOrder(Order order) {
        String sql = "INSERT INTO orders (OrderID, CustID, OrderDate) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,
                order.getOrderId(),
                order.getCustomerId(),
                order.getOrderDate()
        );

}
    @Override
    public boolean updateOrder(Order order) {

        String sql = "UPDATE orders SET CustID=?, OrderDate=? WHERE OrderID=?";
        return jdbcTemplate.update(sql,
                order.getCustomerId(),
                order.getOrderDate(),
                order.getOrderId()
        ) > 0;
    }

    @Override
    public boolean deleteOrder(String id) {
        String sql = "DELETE FROM orders WHERE OrderID=?";
        return jdbcTemplate.update(sql, id) > 0;
    }

    @Override
    public List<Order> getAllOrders() {
        String sql = "SELECT * FROM orders";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Order order = new Order();
            order.setOrderId(rs.getString(1));
            order.setOrderDate(rs.getDate(2));
            order.setCustomerId(rs.getString(3));

            return order;
        });
    }
}
