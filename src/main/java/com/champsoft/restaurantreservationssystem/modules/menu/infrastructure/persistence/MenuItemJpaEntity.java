package com.champsoft.restaurantreservationssystem.modules.menu.infrastructure.persistence;

import com.champsoft.restaurantreservationssystem.modules.menu.domain.model.MenuItemStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "menu_items")
public class MenuItemJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String name;

    public BigDecimal price;

    @Enumerated(EnumType.STRING)
    public MenuItemStatus status;
}

