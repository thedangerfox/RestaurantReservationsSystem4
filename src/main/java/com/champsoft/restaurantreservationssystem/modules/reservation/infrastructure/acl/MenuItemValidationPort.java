package com.champsoft.restaurantreservationssystem.modules.reservation.infrastructure.acl;

import com.champsoft.restaurantreservationssystem.modules.reservation.application.exception.CrossContextValidationException;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.MenuItemValidationPort;
import com.champsoft.restaurantreservationssystem.modules.menu.application.service.MenuItemValidationService;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
class MenuItemValidationAcl implements MenuItemValidationPort {

    private final MenuItemValidationService menuItemValidationService;

    public MenuItemValidationAcl(MenuItemValidationService menuItemValidationService) {
        this.menuItemValidationService = menuItemValidationService;
    }

    @Override
    public void validateMenuItems(Collection<Long> itemIds) {
        for (Long itemId : itemIds) {
            if (!menuItemValidationService.exists(itemId)) {
                throw new CrossContextValidationException("Menu item does not exist: " + itemId);
            }
        }
    }
}
