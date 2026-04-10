package com.champsoft.restaurantreservationssystem.modules.menu.api.dto;

import java.math.BigDecimal;

public record CreateMenuItemRequest(
        String name,
        BigDecimal price
) {}
