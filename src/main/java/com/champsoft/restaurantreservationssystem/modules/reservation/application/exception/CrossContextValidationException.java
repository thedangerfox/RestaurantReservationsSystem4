package com.champsoft.restaurantreservationssystem.modules.reservation.application.exception;

public class CrossContextValidationException extends RuntimeException {
    public CrossContextValidationException(String message) {
        super(message);
    }
}
