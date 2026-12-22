package net.medina.customerservice.service;
import net.medina.customerservice.entities.Customer;
import net.medina.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository  customerRepository){
        this.customerRepository = customerRepository;
    };
    public List<Customer> getAllCustomer(){
        return customerRepository.findAll();
    }
    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer Not Found"));
    };
    public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }

}
