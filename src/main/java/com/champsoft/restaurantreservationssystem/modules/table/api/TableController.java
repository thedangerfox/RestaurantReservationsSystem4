package com.champsoft.restaurantreservationssystem.modules.table.api;

import com.champsoft.restaurantreservationssystem.modules.table.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.table.api.mapper.TableApiMapper;
import com.champsoft.restaurantreservationssystem.modules.table.application.port.in.*;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/tables")
public class TableController {

    private final CreateTableUseCase createUseCase;
    private final UpdateTableUseCase updateUseCase;
    private final DeleteTableUseCase deleteUseCase;
    private final GetTableQuery getQuery;
    private final ListTablesQuery listQuery;
    private final TableRepresentationAssembler assembler;

    public TableController(
            CreateTableUseCase createUseCase,
            UpdateTableUseCase updateUseCase,
            DeleteTableUseCase deleteUseCase,
            GetTableQuery getQuery,
            ListTablesQuery listQuery,
            TableRepresentationAssembler assembler
    ) {
        this.createUseCase = createUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.getQuery = getQuery;
        this.listQuery = listQuery;
        this.assembler = assembler;
    }

    @PostMapping
    public EntityModel<TableResponse> create(@RequestBody CreateTableRequest req) {
        var table = createUseCase.create(TableApiMapper.toCommand(req));
        return assembler.toModel(TableApiMapper.toResponse(table));
    }

    @GetMapping("/{id}")
    public EntityModel<TableResponse> get(@PathVariable("id") Long id) {
        var table = getQuery.get(id);
        return assembler.toModel(TableApiMapper.toResponse(table));
    }

    @GetMapping
    public CollectionModel<EntityModel<TableResponse>> list() {
        var tables = listQuery.list().stream()
                .map(TableApiMapper::toResponse)
                .map(assembler::toModel)
                .toList();

        return CollectionModel.of(
                tables,
                linkTo(methodOn(TableController.class).list()).withSelfRel()
        );
    }

    @PutMapping("/{id}")
    public EntityModel<TableResponse> update(
            @PathVariable("id") Long id,
            @RequestBody UpdateTableRequest req
    ) {
        var table = updateUseCase.update(TableApiMapper.toCommand(id, req));
        return assembler.toModel(TableApiMapper.toResponse(table));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        deleteUseCase.delete(id);
    }
}
