package com.champsoft.restaurantreservationssystem.modules.table.application.service;

import com.champsoft.restaurantreservationssystem.modules.table.application.exception.TableNotFoundException;
import com.champsoft.restaurantreservationssystem.modules.table.application.port.in.*;
import com.champsoft.restaurantreservationssystem.modules.table.application.port.out.TableRepositoryPort;
import com.champsoft.restaurantreservationssystem.modules.table.domain.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TableCrudService implements
        CreateTableUseCase,
        UpdateTableUseCase,
        DeleteTableUseCase,
        GetTableQuery,
        ListTablesQuery {

    private final TableRepositoryPort repo;

    public TableCrudService(TableRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public Table create(CreateTableCommand cmd) {
        var table = new Table(
                new TableId(null),
                new TableNumber(cmd.tableNumber()),
                new TableCapacity(cmd.capacity())
        );
        return repo.save(table);
    }

    @Override
    @Transactional
    public Table update(UpdateTableCommand cmd) {
        var table = repo.findById(cmd.id())
                .orElseThrow(() -> new TableNotFoundException(cmd.id()));

        table.update(
                new TableNumber(cmd.tableNumber()),
                new TableCapacity(cmd.capacity())
        );

        return repo.save(table);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (repo.findById(id).isEmpty()) {
            throw new TableNotFoundException(id);
        }
        repo.deleteById(id);
    }

    @Override
    public Table get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new TableNotFoundException(id));
    }

    @Override
    public List<Table> list() {
        return repo.findAll();
    }
}
