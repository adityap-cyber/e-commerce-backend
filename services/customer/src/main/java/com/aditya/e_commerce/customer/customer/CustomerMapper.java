package com.aditya.e_commerce.customer.customer;

import org.springframework.stereotype.Service;

@Service
public class CustomerMapper {

    public Customer mapTo(CustomerRequest request) {

        return Customer.builder().id(request.id()).firstName(request.firstName()).laststName(request.lastName()).email(request.email()).address(request.address()).build();
    }

    public CustomerResponse customerResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLaststName(),
                customer.getEmail(),
                customer.getAddress()
        );
    }
}
