package com.aditya.e_commerce.customer.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(
        String id ,
        @NotNull(message = "firstName is Required")
        String firstName,
        @NotNull(message = "lastName is Required")
        String lastName,
        @NotNull(message = "email is Required")
        @Email(message="valid email required")
        String email,
        Address address
) {

}
