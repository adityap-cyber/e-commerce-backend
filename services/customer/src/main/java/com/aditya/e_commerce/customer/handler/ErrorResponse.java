package com.aditya.e_commerce.customer.handler;

import java.util.HashMap;

public record ErrorResponse(
        HashMap<String,String> errors
) {
}
