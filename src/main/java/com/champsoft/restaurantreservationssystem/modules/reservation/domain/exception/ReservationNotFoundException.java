package com.champsoft.restaurantreservationssystem.modules.reservation.domain.exception;

public class ReservationNotFoundException extends DomainException {
    public ReservationNotFoundException(Long id) {
        super("Reservation not found: " + id);
    }
}
