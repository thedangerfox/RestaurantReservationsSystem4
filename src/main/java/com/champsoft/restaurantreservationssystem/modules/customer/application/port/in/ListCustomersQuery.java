package com.champsoft.restaurantreservationssystem.modules.customer.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.Customer;
import java.util.List;

public interface ListCustomersQuery {
    List<Customer> list();
}
