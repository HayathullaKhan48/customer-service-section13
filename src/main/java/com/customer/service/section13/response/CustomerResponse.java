package com.customer.service.section13.response;

import com.customer.service.section13.enums.CustomerStatus;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerResponse {
    private Long customerId;
    private String userName;
    private Integer customerAge;
    private String customerEmailAddress;
    private String customerMobileNumber;
    private AddressResponse customerAddress;
    private CustomerStatus userStatus;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}