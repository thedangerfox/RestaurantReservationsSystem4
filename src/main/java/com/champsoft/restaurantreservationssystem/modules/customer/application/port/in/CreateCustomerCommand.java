package com.champsoft.restaurantreservationssystem.modules.customer.application.port.in;

public record CreateCustomerCommand(
        String fullName,
        String phone
) {}
