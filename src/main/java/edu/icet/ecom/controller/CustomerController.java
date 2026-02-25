package edu.icet.ecom.controller;
import edu.icet.ecom.model.Customer;
import edu.icet.ecom.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@CrossOrigin

public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/add")
    public int addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);
    }
        @PutMapping("/update")
        public boolean updateCustomer(@RequestBody Customer customer) {
            return customerService.updateCustomer(customer);
    }
        @DeleteMapping("/delete/{id}")
        public boolean deleteCustomer(@PathVariable String id) {
            return customerService.deleteCustomer(id);
    }
    @GetMapping("/all")
    public List<Customer>customerList(){
        return customerService.getAll();
    }
}
