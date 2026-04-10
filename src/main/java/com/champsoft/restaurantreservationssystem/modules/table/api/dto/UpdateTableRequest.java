package com.champsoft.restaurantreservationssystem.modules.table.api.dto;

public record UpdateTableRequest(
        Integer tableNumber,
        Integer capacity
) {}
