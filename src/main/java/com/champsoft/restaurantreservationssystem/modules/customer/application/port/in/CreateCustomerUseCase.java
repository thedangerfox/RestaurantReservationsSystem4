package com.champsoft.restaurantreservationssystem.modules.customer.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.Customer;

public interface CreateCustomerUseCase {
    Customer create(CreateCustomerCommand command);
}
