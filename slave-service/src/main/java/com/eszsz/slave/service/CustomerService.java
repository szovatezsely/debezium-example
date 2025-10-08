package com.eszsz.slave.service;

import com.eszsz.slave.entity.Customer;
import com.eszsz.slave.repository.CustomerRepository;
import io.debezium.data.Envelope;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(new Customer());
    }

    public Customer createCustomer(Customer customer) {
        // You can add additional validation or business logic here
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        // You can add additional validation or business logic here
        if (customerRepository.existsById(id)) {
            updatedCustomer.setId(id);
            return customerRepository.save(updatedCustomer);
        }
        return new Customer(); // or throw an exception indicating not found
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public void replicateData(Map<String, Object> customerData, Envelope.Operation operation) {
        final Customer customer = mapToCustomer(operation, customerData);
        System.out.println(customer);
        if (Envelope.Operation.DELETE == operation) {
            System.out.println("delete the record");
            customerRepository.deleteById(customer.getId());
        } else {
            System.out.println("inserting the record");
            customerRepository.save(customer);
        }
    }

    public static Customer mapToCustomer(Envelope.Operation operation, Map<String, Object> map) {
        Customer customer = new Customer();
        // We need to check if it is CREATE OR UPDATE, since repository.save() working differently.
        // If it is a create, the save will fail if id is set.
        if (Envelope.Operation.CREATE != operation && map.containsKey("id") && map.get("id") instanceof Number) {
            customer.setId(((Number) map.get("id")).longValue());
        }
        if (map.containsKey("full_name") && map.get("full_name") instanceof String) {
            customer.setFullName((String) map.get("full_name"));
        }
        if (map.containsKey("email") && map.get("email") instanceof String) {
            customer.setEmail((String) map.get("email"));
        }
        return customer;
    }
}
