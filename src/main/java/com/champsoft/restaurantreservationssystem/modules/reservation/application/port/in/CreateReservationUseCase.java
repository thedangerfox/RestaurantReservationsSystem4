package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.reservation.domain.model.Reservation;

public interface CreateReservationUseCase {
    Reservation createReservation(CreateReservationCommand command);
}

