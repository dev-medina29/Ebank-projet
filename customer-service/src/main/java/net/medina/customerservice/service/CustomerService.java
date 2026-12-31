//package net.medina.customerservice.service;
//import net.medina.customerservice.entities.Customer;
//import net.medina.customerservice.repository.CustomerRepository;
//import org.springframework.ai.mcp.annotation.McpTool;
//import org.springframework.ai.mcp.annotation.McpToolParam;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class CustomerService {
//    private CustomerRepository customerRepository;
//
//    public CustomerService(CustomerRepository  customerRepository){
//        this.customerRepository = customerRepository;
//    };
//
//    @McpTool(description ="Get All Customers" )
//    public List<Customer> getAllCustomer(){
//        return customerRepository.findAll();
//    }
//
//    @McpTool(description = "Find a customer by ID")
//    public Customer getCustomerById(@McpToolParam(description = "The customer id") Long id){
//        return customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer Not Found"));
//    };
//    @McpTool(description = "Save a new customer")
//    public Customer saveCustomer(@McpToolParam(description = "The customer to save") Customer customer){
//        return customerRepository.save(customer);
//    }
//
//}
package net.medina.customerservice.service;

import net.medina.customerservice.entities.Customer;
import net.medina.customerservice.repository.CustomerRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @McpTool(description = "Get All Customers")
    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    @McpTool(description = "Find a customer by ID")
    public Customer getCustomerById(
            @McpToolParam(description = "The customer id") Long id
    ) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer Not Found")
                );
    }

    @McpTool(description = "Create a new customer using name and email. The customer ID is generated automatically.")
    public Customer saveCustomer(
            @McpToolParam(description = "Customer name") String name,
            @McpToolParam(description = "Customer email") String email
    ) {

        Customer customer = new Customer();

        customer.setName(name);
        customer.setEmail(email);

        return customerRepository.save(customer);
    }
    // Méthode utilisée par le REST Controller
    public Customer saveCustomer(Customer customer) {
//        customer.setId(null);
        return customerRepository.save(customer);
    }

}
