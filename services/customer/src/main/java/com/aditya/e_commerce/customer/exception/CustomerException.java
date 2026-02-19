package com.aditya.e_commerce.customer.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CustomerException extends RuntimeException {
    private final String msg;
}
