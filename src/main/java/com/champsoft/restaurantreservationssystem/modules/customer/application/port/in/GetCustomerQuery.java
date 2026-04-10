package com.champsoft.restaurantreservationssystem.modules.customer.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.Customer;

public interface GetCustomerQuery {
    Customer get(Long id);
}
