package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in;

import java.time.LocalDateTime;
import java.util.List;

public record UpdateReservationCommand(
        Long id,
        LocalDateTime reservationTime,
        int partySize,
        List<PreOrderItemCommand> preOrderItems
) {}
