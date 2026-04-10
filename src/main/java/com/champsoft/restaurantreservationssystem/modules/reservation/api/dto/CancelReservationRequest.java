package com.champsoft.restaurantreservationssystem.modules.reservation.api.dto;

import jakarta.validation.constraints.NotNull;

public record CancelReservationRequest(
        @NotNull Long id
) {}
