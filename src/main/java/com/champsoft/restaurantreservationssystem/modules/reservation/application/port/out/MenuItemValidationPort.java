package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out;

import java.util.Collection;

public interface MenuItemValidationPort {
    void validateMenuItems(Collection<Long> itemIds);
}

