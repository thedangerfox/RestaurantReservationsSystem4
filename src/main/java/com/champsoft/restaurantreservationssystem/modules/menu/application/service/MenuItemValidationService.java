package com.champsoft.restaurantreservationssystem.modules.menu.application.service;

import com.champsoft.restaurantreservationssystem.modules.menu.application.port.out.MenuItemRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class MenuItemValidationService {

    private final MenuItemRepositoryPort repo;

    public MenuItemValidationService(MenuItemRepositoryPort repo) {
        this.repo = repo;
    }

    public boolean exists(Long id) {
        return repo.findById(id).isPresent();
    }
}
