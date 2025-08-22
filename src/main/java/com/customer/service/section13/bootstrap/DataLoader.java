package com.customer.service.section13.bootstrap;

import com.customer.service.section13.entity.AddressModel;
import com.customer.service.section13.entity.CustomerModel;
import com.customer.service.section13.enums.CustomerStatus;
import com.customer.service.section13.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * DataLoader is responsible for inserting 100 dummy customer records
 * into the database when the application starts.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    public DataLoader(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        if (customerRepository.count() < 105) {
            /**
            List<CustomerModel> customers = new ArrayList<>();
            Random random = new Random();
            for (int i = 1; i <= 10; i++) {
                AddressModel addr = AddressModel.builder()
                        .doorNumber("DNO-" + i)
                        .street("Street " + i)
                        .landMark("Near Park " + i)
                        .city("Chinnamandem")
                        .state("AP")
                        .country("India")
                        .pinCode("516214")
                        .build();

                CustomerModel customer = CustomerModel.builder()
                        .userName("User" + i)
                        .customerAge(18 + random.nextInt(30))
                        .customerEmailAddress("user" + i + "@gmail.com")
                        .customerMobileNumber("987654" + String.format("%05d", i))
                        .customerAddress(addr)
                        .userStatus(CustomerStatus.ACTIVE)
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build();

                addr.setCustomer(customer);
                customers.add(customer);
            }
            customerRepository.saveAll(customers);
            System.out.println("100 dummy customers (with addresses) inserted into database.");
        */
        }
    }
}

