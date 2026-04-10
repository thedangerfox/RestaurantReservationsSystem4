package com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out;

import java.time.LocalDateTime;

public interface TableAvailabilityPort {
    void ensureTableAvailable(Long tableId, LocalDateTime time, int partySize);
}

