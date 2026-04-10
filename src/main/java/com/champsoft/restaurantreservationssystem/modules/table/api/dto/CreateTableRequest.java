package com.champsoft.restaurantreservationssystem.modules.table.api.dto;

public record CreateTableRequest(
        Integer tableNumber,
        Integer capacity
) {}
