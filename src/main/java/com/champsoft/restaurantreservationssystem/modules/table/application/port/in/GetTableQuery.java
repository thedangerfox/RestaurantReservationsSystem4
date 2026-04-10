package com.champsoft.restaurantreservationssystem.modules.table.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.table.domain.model.Table;

public interface GetTableQuery {
    Table get(Long id);
}
