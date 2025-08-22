package com.customer.service.section13.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressRequest {
    private String doorNumber;
    private String street;
    private String landMark;
    private String city;
    private String state;
    private String country;
    private String pinCode;
}
