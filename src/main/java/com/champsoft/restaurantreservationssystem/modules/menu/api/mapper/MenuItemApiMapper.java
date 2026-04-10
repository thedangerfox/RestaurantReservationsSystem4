package com.champsoft.restaurantreservationssystem.modules.menu.api.mapper;

import com.champsoft.restaurantreservationssystem.modules.menu.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.menu.application.port.in.*;
import com.champsoft.restaurantreservationssystem.modules.menu.domain.model.MenuItem;

public class MenuItemApiMapper {

    public static CreateMenuItemCommand toCommand(CreateMenuItemRequest req) {
        return new CreateMenuItemCommand(req.name(), req.price());
    }

    public static UpdateMenuItemCommand toCommand(Long id, UpdateMenuItemRequest req) {
        return new UpdateMenuItemCommand(id, req.name(), req.price());
    }

    public static MenuItemResponse toResponse(MenuItem item) {
        return new MenuItemResponse(
                item.id().value(),
                item.name().value(),
                item.price().value(),
                item.status().name()
        );
    }
}
