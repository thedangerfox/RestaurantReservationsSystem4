package com.champsoft.restaurantreservationssystem.modules.customer.api.dto;

public record CreateCustomerRequest(
        String fullName,
        String phone
) {}
