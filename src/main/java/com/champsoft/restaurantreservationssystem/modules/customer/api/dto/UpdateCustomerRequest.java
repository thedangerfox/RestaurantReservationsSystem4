package com.champsoft.restaurantreservationssystem.modules.customer.api.dto;

public record UpdateCustomerRequest(
        String fullName,
        String phone
) {}
