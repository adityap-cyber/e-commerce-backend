package com.aditya.e_commerce.customer.customer;



public record CustomerResponse(
        String id ,

        String firstName,

        String lastName,

        String email,
        Address address
) {

}
