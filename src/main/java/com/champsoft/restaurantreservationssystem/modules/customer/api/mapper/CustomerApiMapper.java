package com.champsoft.restaurantreservationssystem.modules.customer.api.mapper;

import com.champsoft.restaurantreservationssystem.modules.customer.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.*;
import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.Customer;

public class CustomerApiMapper {

    public static CreateCustomerCommand toCommand(CreateCustomerRequest req) {
        return new CreateCustomerCommand(req.fullName(), req.phone());
    }

    public static UpdateCustomerCommand toCommand(Long id, UpdateCustomerRequest req) {
        return new UpdateCustomerCommand(id, req.fullName(), req.phone());
    }

    public static CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.id().value(),
                c.name().value(),
                c.phone().value(),
                c.status().name()
        );
    }
}
