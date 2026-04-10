package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in;

import java.time.LocalDateTime;
import java.util.List;

public record CreateReservationCommand(
        Long customerId,
        Long tableId,
        LocalDateTime reservationTime,
        int partySize,
        List<PreOrderItemCommand> preOrderItems
) {}
