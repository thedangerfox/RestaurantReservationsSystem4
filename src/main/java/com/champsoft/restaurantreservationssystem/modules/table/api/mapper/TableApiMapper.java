package com.champsoft.restaurantreservationssystem.modules.table.api.mapper;

import com.champsoft.restaurantreservationssystem.modules.table.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.table.application.port.in.*;
import com.champsoft.restaurantreservationssystem.modules.table.domain.model.Table;

public class TableApiMapper {

    public static CreateTableCommand toCommand(CreateTableRequest req) {
        return new CreateTableCommand(req.tableNumber(), req.capacity());
    }

    public static UpdateTableCommand toCommand(Long id, UpdateTableRequest req) {
        return new UpdateTableCommand(id, req.tableNumber(), req.capacity());
    }

    public static TableResponse toResponse(Table t) {
        return new TableResponse(
                t.id().value(),
                t.number().value(),
                t.capacity().value(),
                t.status().name()
        );
    }
}
