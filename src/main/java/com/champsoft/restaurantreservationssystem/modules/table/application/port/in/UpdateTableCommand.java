package com.champsoft.restaurantreservationssystem.modules.table.application.port.in;

public record UpdateTableCommand(
        Long id,
        Integer tableNumber,
        Integer capacity
) {}
