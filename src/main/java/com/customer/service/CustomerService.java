package com.customer.service;

import com.customer.dto.CustomerRequestDTO;
import com.customer.dto.CustomerResponseDTO;
import com.customer.entity.Customer;
import com.customer.exception.CustomerNotFoundException;
import com.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository)
    {
        this.customerRepository=customerRepository;
    }

    public CustomerResponseDTO createCustomer(CustomerRequestDTO dto)
    {
        Customer customer = Customer.builder()
                .name(dto.name())
                .email(dto.email()).build();
        Customer saved = customerRepository.save(customer);
        return dtoResponse(saved);
    }

    public CustomerResponseDTO getCustomerById(Long id)
    {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        return dtoResponse(customer);
    }

    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO dto)
    {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()->new CustomerNotFoundException(id));
        customer.setName(dto.name());
        customer.setEmail(dto.email());

        Customer updated = customerRepository.save(customer);
        return  dtoResponse(updated);

    }

    public void deleteCustomer(Long id)
    {
        if(!customerRepository.existsById(id)){
            throw new CustomerNotFoundException(id);
        }
        customerRepository.deleteById(id);
    }

    private CustomerResponseDTO dtoResponse(Customer customer)
    {
        return new CustomerResponseDTO(customer.getId(), customer.getName(), customer.getEmail());
    }
}
