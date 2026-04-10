package com.champsoft.restaurantreservationssystem.modules.menu.api.dto;

import java.math.BigDecimal;

public record UpdateMenuItemRequest(
        String name,
        BigDecimal price
) {}
