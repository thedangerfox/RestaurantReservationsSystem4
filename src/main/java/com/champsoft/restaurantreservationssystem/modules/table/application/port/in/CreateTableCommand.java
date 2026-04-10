package com.champsoft.restaurantreservationssystem.modules.table.application.port.in;

public record CreateTableCommand(
        Integer tableNumber,
        Integer capacity
) {}
