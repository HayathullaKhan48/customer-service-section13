package com.customer.service.section13.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressResponse {
    private Long id;
    private String doorNumber;
    private String street;
    private String landMark;
    private String city;
    private String state;
    private String country;
    private String pinCode;
}
