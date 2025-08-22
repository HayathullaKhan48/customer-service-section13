package com.customer.service.section13.mapper;

import com.customer.service.section13.entity.AddressModel;
import com.customer.service.section13.entity.CustomerModel;
import com.customer.service.section13.enums.CustomerStatus;
import com.customer.service.section13.request.AddressRequest;
import com.customer.service.section13.request.CustomerRequest;
import com.customer.service.section13.response.AddressResponse;
import com.customer.service.section13.response.CustomerResponse;

import java.time.LocalDateTime;

import static com.customer.service.section13.util.CustomerUtil.autoGenerateHashPassword;
/**
 * The CustomerMapper class is responsible for converting between
 * CustomerRequest <--> CustomerModel and CustomerModel <--> CustomerResponse.
 * <p>
 * This ensures a clean separation between API layer (DTOs) and persistence layer (Entity).
 */
public class CustomerMapper {

    /**
     * Converts a CustomerRequest object (from API input) to a CustomerModel object (entity).
     *
     * @param request the input data from the client
     * @return a fully constructed CustomerModel with encrypted password, default ACTIVE status,
     * and timestamps for createdDate and updatedDate.
     */
    public static CustomerModel toCustomerModel(CustomerRequest request) {
        return CustomerModel.builder()
                .userName(request.getUserName())
                .customerAge(request.getCustomerAge())
                .customerMobileNumber(request.getCustomerMobileNumber())
                .customerEmailAddress(request.getCustomerEmailAddress())
                .customerAddress(toAddressModel(request.getCustomerAddress()))
                .userStatus(CustomerStatus.ACTIVE)
                .password(autoGenerateHashPassword())
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();
    }

    /**
     * Converts a CustomerModel object (entity) to a CustomerResponse object (API output).
     *
     * @param model the entity from the database
     * @return a CustomerResponse that includes all fields except the password
     */
    public static CustomerResponse toCustomerResponse(CustomerModel model) {
        return CustomerResponse.builder()
                .customerId(model.getCustomerId())
                .userName(model.getUserName())
                .customerAge(model.getCustomerAge())
                .customerMobileNumber(model.getCustomerMobileNumber())
                .customerEmailAddress(model.getCustomerEmailAddress())
                .customerAddress(toAddressResponse(model.getCustomerAddress()))
                .userStatus(model.getUserStatus())
                .createdDate(model.getCreatedDate())
                .updatedDate(model.getUpdatedDate())
                .build();
    }

    public static AddressModel toAddressModel(AddressRequest request){
        if (request == null) return null;
        return AddressModel.builder()
                .doorNumber(request.getDoorNumber())
                .street(request.getStreet())
                .landMark(request.getLandMark())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .pinCode(request.getPinCode())
                .build();
    }

    public static AddressResponse toAddressResponse(AddressModel model){
        if (model ==null)return null;
        return AddressResponse.builder()
                .id(model.getId())
                .doorNumber(model.getDoorNumber())
                .street(model.getStreet())
                .landMark(model.getLandMark())
                .city(model.getCity())
                .state(model.getState())
                .country(model.getCountry())
                .pinCode(model.getPinCode())
                .build();
    }

    public static void copyToExisting(CustomerModel model, CustomerRequest request) {
        model.setUserName(request.getUserName());
        model.setCustomerAge(request.getCustomerAge());
        model.setCustomerEmailAddress(request.getCustomerEmailAddress());
        model.setUpdatedDate(LocalDateTime.now());

        if (request.getCustomerAddress() != null) {
            AddressRequest ar = request.getCustomerAddress();
            AddressModel address = model.getCustomerAddress();
            if (address == null) {
                address = toAddressModel(ar);
                model.setCustomerAddress(address);
            } else {
                address.setDoorNumber(ar.getDoorNumber());
                address.setStreet(ar.getStreet());
                address.setLandMark(ar.getLandMark());
                address.setCity(ar.getCity());
                address.setState(ar.getState());
                address.setCountry(ar.getCountry());
                address.setPinCode(ar.getPinCode());
            }
        }
    }
}
