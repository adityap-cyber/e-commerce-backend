package com.aditya.e_commerce.customer.customer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<String>createCustomer(@RequestBody @Valid CustomerRequest request){
        return ResponseEntity.ok(customerService.createCustomer(request));
    }
    @PutMapping("/update")
    public ResponseEntity<?>updateCustomer(@RequestBody @Valid CustomerRequest request){
        customerService.update(request);
        return ResponseEntity.accepted().build();
    }
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> findAll(){
        return ResponseEntity.ok(customerService.findAll());
    }
    @GetMapping("/findById/{customer-id}")
    public ResponseEntity<CustomerResponse>findById(@PathVariable("customer-id") String customerId){
        return ResponseEntity.ok(customerService.findById(customerId));
    }
    @DeleteMapping("/delete/{customer-id}")
    public ResponseEntity<?>delete(@PathVariable("customer-id") String customerId){
        customerService.delete(customerId);
        return ResponseEntity.accepted().build();
    }

}
