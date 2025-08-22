package com.customer.service.section13.request;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerRequest {
    private String userName;
    private Integer customerAge;
    private String customerMobileNumber;
    private String customerEmailAddress;
    private AddressRequest customerAddress;
}
