package edu.icet.ecom.service.impl;

import edu.icet.ecom.model.Customer;
import edu.icet.ecom.repository.CustomerRepository;
import edu.icet.ecom.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Override
    public int addCustomer(Customer customerDto) {
        return customerRepository.addCustomer(customerDto);
    }

    @Override
    public boolean updateCustomer(Customer customerDto) {
        return customerRepository.updateCustomer(customerDto);
    }

    @Override
    public boolean deleteCustomer(String id) {
      return customerRepository.deleteCustomer(id);
    }

    @Override
    public List<Customer> getAll() {
        return customerRepository.getAll();
    }
}
