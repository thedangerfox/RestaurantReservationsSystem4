package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out;

public interface CustomerLookupPort {
    boolean existsById(Long customerId);
}

