package com.customer.controller;

import com.customer.dto.CustomerRequestDTO;
import com.customer.dto.CustomerResponseDTO;
import com.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController
{
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService)
    {
        this.customerService=customerService;
    }

    @PostMapping("/create")
    public CustomerResponseDTO createCustomer(@Valid  @RequestBody CustomerRequestDTO dto)
    {
        return customerService.createCustomer(dto);
    }

    @GetMapping("/get/{id}")
    public CustomerResponseDTO getCustomerById(@PathVariable  Long id)
    {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/update/{id}")
    public CustomerResponseDTO updateCustomerById(@PathVariable Long id, @Valid @RequestBody CustomerRequestDTO dto)
    {
        return customerService.updateCustomer(id,dto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Long id)
    {
        customerService.deleteCustomer(id);
    }
}
