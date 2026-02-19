package com.aditya.e_commerce.customer.customer;

import com.aditya.e_commerce.customer.exception.CustomerException;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static java.lang.String.format;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    ;

    public @Nullable String createCustomer(CustomerRequest request) {
        var customer = customerRepository.save(customerMapper.mapTo(request));
        return customer.getId();
    }

    public void update(@Valid CustomerRequest request) {
        var customer = customerRepository.findById(request.id()).orElseThrow(() -> new CustomerException(
                format("Invalid Customer : No Such Customer Exists", request.id())
        ));
        merger(customer, request);
        customerRepository.save(customer);
    }

    private void merger(Customer customer, @Valid CustomerRequest request) {
        if (StringUtils.isNotBlank(request.id())) {
            customer.setId(request.id());
        }
        if (StringUtils.isNotBlank(request.firstName())) {
            customer.setFirstName(request.firstName());
        }
        if (StringUtils.isNotBlank(request.lastName())) {
            customer.setLaststName(request.lastName());
        }
        if (StringUtils.isNotBlank(request.email())) {
            customer.setEmail(request.email());
        }
        if (request.address() != null) {
            customer.setAddress(request.address());
        }
    }

    public @Nullable List<CustomerResponse> findAll() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::customerResponse)
                .collect(Collectors.toList());
    }

    public @Nullable CustomerResponse findById(String customerId) {
        var customer = customerRepository.findById(customerId).orElseThrow(
                () -> new CustomerException(format("No Such Customer exists"))
        );
        return customerMapper.customerResponse(customer);
    }

    public void delete(String customerId) {

        customerRepository.deleteById(customerId);
    }
}