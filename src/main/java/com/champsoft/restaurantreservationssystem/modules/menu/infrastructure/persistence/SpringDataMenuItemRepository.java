package com.champsoft.restaurantreservationssystem.modules.menu.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataMenuItemRepository
        extends JpaRepository<MenuItemJpaEntity, Long> {
}
