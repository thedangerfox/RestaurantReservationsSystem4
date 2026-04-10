package com.champsoft.restaurantreservationssystem.modules.reservation.api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record UpdateReservationRequest(
        @NotNull LocalDateTime reservationTime,
        @NotNull Integer partySize,
        List<PreOrderItemRequest> preOrderItems
) {}
