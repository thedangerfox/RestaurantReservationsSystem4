package com.champsoft.restaurantreservationssystem.modules.reservation.api.dto;

import com.champsoft.restaurantreservationssystem.modules.reservation.domain.model.ReservationStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ReservationResponse(
        String id,
        Long customerId,
        Long tableId,
        LocalDateTime reservationTime,
        int partySize,
        ReservationStatus status,
        List<PreOrderItemResponse> preOrderItems
) {}
