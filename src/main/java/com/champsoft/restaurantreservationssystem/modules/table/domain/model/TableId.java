package com.champsoft.restaurantreservationssystem.modules.table.domain.model;

public record TableId(Long value) {
    public TableId {
        if (value != null && value <= 0)
            throw new IllegalArgumentException("TableId must be positive");
    }
}
