package com.champsoft.restaurantreservationssystem.modules.menu.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.menu.domain.model.MenuItem;

public interface CreateMenuItemUseCase {
    MenuItem create(CreateMenuItemCommand command);
}
