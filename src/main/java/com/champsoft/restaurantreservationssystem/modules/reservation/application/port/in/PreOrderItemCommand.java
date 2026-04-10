package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in;

public record PreOrderItemCommand(
        Long itemId,
        int quantity
) {}
