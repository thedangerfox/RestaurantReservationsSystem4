package com.champsoft.restaurantreservationssystem.modules.menu.application.port.in;

import java.math.BigDecimal;

public record UpdateMenuItemCommand(
        Long id,
        String name,
        BigDecimal price
) {}
