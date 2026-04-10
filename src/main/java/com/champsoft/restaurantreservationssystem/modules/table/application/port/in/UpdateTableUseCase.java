package com.champsoft.restaurantreservationssystem.modules.table.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.table.domain.model.Table;

public interface UpdateTableUseCase {
    Table update(UpdateTableCommand command);
}
