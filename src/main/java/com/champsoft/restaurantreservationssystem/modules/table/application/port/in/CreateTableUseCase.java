package com.champsoft.restaurantreservationssystem.modules.table.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.table.domain.model.Table;

public interface CreateTableUseCase {
    Table create(CreateTableCommand command);
}
