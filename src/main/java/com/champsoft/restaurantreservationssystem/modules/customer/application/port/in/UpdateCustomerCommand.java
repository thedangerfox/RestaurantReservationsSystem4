package com.champsoft.restaurantreservationssystem.modules.customer.application.port.in;

public record UpdateCustomerCommand(
        Long id,
        String fullName,
        String phone
) {}
