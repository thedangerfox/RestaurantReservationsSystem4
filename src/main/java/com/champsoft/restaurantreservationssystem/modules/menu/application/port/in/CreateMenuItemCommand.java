package com.champsoft.restaurantreservationssystem.modules.menu.application.port.in;

import java.math.BigDecimal;

public record CreateMenuItemCommand(
        String name,
        BigDecimal price
) {}
