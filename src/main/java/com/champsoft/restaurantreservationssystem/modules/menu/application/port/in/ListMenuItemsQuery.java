package com.champsoft.restaurantreservationssystem.modules.menu.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.menu.domain.model.MenuItem;

import java.util.List;

public interface ListMenuItemsQuery {
    List<MenuItem> list();
}
