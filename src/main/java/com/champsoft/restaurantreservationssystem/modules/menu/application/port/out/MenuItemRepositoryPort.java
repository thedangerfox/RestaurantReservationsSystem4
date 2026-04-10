package com.champsoft.restaurantreservationssystem.modules.menu.application.port.out;

import com.champsoft.restaurantreservationssystem.modules.menu.domain.model.MenuItem;

import java.util.List;
import java.util.Optional;

public interface MenuItemRepositoryPort {

    MenuItem save(MenuItem item);

    Optional<MenuItem> findById(Long id);

    List<MenuItem> findAll();

    void deleteById(Long id);
}
