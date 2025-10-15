package com.carconnect.customer.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateCustomerReq {

    @NotBlank
    private String username;  // from Auth Service

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private String contactNum;
}