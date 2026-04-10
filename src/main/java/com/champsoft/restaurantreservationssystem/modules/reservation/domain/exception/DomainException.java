package com.champsoft.restaurantreservationssystem.modules.reservation.domain.exception;

public abstract class DomainException extends RuntimeException {
    protected DomainException(String message) {
        super(message);
    }
}
