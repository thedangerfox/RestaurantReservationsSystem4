package com.champsoft.restaurantreservationssystem.modules.reservation.api.dto;

import jakarta.validation.constraints.NotNull;

public record PreOrderItemRequest(
        @NotNull Long itemId,
        @NotNull Integer quantity
) {}
