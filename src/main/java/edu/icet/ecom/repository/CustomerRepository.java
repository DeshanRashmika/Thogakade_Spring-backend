package edu.icet.ecom.repository;

import edu.icet.ecom.model.Customer;

import java.util.List;

public interface CustomerRepository {
    int addCustomer(Customer customerDto);
    boolean updateCustomer(Customer customerDto);
    boolean deleteCustomer(String id);
    List<Customer>getAll();
}
