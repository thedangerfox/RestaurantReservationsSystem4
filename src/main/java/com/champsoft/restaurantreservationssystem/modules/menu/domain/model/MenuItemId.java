package com.champsoft.restaurantreservationssystem.modules.menu.domain.model;


public record MenuItemId(Long value) {
    public MenuItemId {
        if (value != null && value <= 0)
            throw new IllegalArgumentException("MenuItemId must be positive");
    }
}

