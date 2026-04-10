package com.champsoft.restaurantreservationssystem.modules.customer.infrastructure.persistence;

import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.*;

public class CustomerMapper {

    public static Customer toDomain(CustomerJpaEntity e) {
        return new Customer(
                new CustomerId(e.id),
                new CustomerName(e.fullName),
                new CustomerPhone(e.phone)
        );
    }

    public static CustomerJpaEntity toEntity(Customer c) {
        var e = new CustomerJpaEntity();
        e.id = c.id() != null ? c.id().value() : null;
        e.fullName = c.name().value();
        e.phone = c.phone().value();
        e.status = c.status();
        return e;
    }
}
