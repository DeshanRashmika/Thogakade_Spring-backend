package edu.icet.ecom.service;
import edu.icet.ecom.model.Customer;
import java.util.List;

public interface CustomerService {
        int addCustomer(Customer customerDto);
        boolean updateCustomer(Customer customerDto);
        boolean deleteCustomer(String id);
        List<Customer> getAll();
}
