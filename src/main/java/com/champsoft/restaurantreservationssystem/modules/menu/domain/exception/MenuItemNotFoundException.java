package com.champsoft.restaurantreservationssystem.modules.menu.domain.exception;

public class MenuItemNotFoundException extends RuntimeException {
    public MenuItemNotFoundException(Long id) {
        super("Menu item not found: " + id);
    }
}
