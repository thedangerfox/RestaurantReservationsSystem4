package com.champsoft.restaurantreservationssystem.modules.reservation.infrastructure.acl;

import com.champsoft.restaurantreservationssystem.modules.reservation.application.exception.CrossContextValidationException;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.TableAvailabilityPort;
import com.champsoft.restaurantreservationssystem.modules.table.application.port.out.TableRepositoryPort;
import com.champsoft.restaurantreservationssystem.modules.table.domain.model.TableStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
class TableAvailabilityAcl implements TableAvailabilityPort {

    private final TableRepositoryPort tableRepository;

    public TableAvailabilityAcl(TableRepositoryPort tableRepository) {
        this.tableRepository = tableRepository;
    }

    @Override
    public void ensureTableAvailable(Long tableId, LocalDateTime time, int partySize) {
        var table = tableRepository.findById(tableId)
                .orElseThrow(() -> new CrossContextValidationException("Table does not exist: " + tableId));

        if (table.status() != TableStatus.AVAILABLE) {
            throw new CrossContextValidationException("Table is not available: " + tableId);
        }

        if (table.capacity().value() < partySize) {
            throw new CrossContextValidationException(
                    "Table capacity (" + table.capacity().value() + ") is less than party size (" + partySize + ")");
        }
    }
}
