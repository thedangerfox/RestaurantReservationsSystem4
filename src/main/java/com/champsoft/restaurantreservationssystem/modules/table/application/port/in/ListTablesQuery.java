package com.champsoft.restaurantreservationssystem.modules.table.application.port.in;

import com.champsoft.restaurantreservationssystem.modules.table.domain.model.Table;
import java.util.List;

public interface ListTablesQuery {
    List<Table> list();
}
