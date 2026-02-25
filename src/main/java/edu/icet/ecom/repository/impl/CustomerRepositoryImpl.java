package edu.icet.ecom.repository.impl;

import edu.icet.ecom.model.Customer;
import edu.icet.ecom.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.sql.Date;

@Repository
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepository {
    final private JdbcTemplate jdbcTemplate;

    @Override
    public int addCustomer(Customer customerDto) {
        String sql = "INSERT INTO customer (CustID, CustTitle, CustName, DOB, salary, CustAddress, City, Province, PostalCode) VALUES(?,?,?,?,?,?,?,?,?)";
       return jdbcTemplate.update(sql,
                customerDto.getId(),
                customerDto.getTitle(),
                customerDto.getName(),
                customerDto.getDob() != null ? Date.valueOf(customerDto.getDob()) : null,
                customerDto.getSalary(),
                customerDto.getAddress(),
                customerDto.getCity(),
                customerDto.getProvince(),
                customerDto.getPostalCode()
        );
    }

    @Override
    public boolean updateCustomer(Customer customerDto) {
        String sql = "UPDATE customer SET CustTitle=?, CustName=?, DOB=?, salary=?, CustAddress=?, City=?, Province=?, PostalCode=? WHERE CustID=?";
        return jdbcTemplate.update(sql,
                customerDto.getTitle(),
                customerDto.getName(),
                customerDto.getDob() != null ? Date.valueOf(customerDto.getDob()) : null,
                customerDto.getSalary(),
                customerDto.getAddress(),
                customerDto.getCity(),
                customerDto.getProvince(),
                customerDto.getPostalCode(),
                customerDto.getId()
        ) > 0;
    }

    @Override
    public boolean deleteCustomer(String id) {
        String sql = "DELETE FROM customer WHERE CustID=?";
        return jdbcTemplate.update(sql, id) > 0;
    }

    @Override
    public List<Customer> getAll() {
        String sql = "SELECT CustID, CustTitle, CustName, DOB, salary, CustAddress, City, Province, PostalCode FROM customer";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Customer customer = new Customer();
            customer.setId(rs.getString(1));
            customer.setTitle(rs.getString(2));
            customer.setName(rs.getString(3));
            java.sql.Date sqlDate = rs.getDate(4);
            customer.setSalary(rs.getDouble(5));
            customer.setAddress(rs.getString(6));
            customer.setCity(rs.getString(7));
            customer.setProvince(rs.getString(8));
            Integer postal = rs.getObject(9, Integer.class);
            customer.setPostalCode(postal);

            return customer;
        });
       }
    }
