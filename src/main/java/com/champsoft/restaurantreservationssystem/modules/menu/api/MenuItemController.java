package com.champsoft.restaurantreservationssystem.modules.menu.api;


import com.champsoft.restaurantreservationssystem.modules.menu.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.menu.api.mapper.MenuItemApiMapper;
import com.champsoft.restaurantreservationssystem.modules.menu.application.port.in.*;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final CreateMenuItemUseCase createUseCase;
    private final UpdateMenuItemUseCase updateUseCase;
    private final DeleteMenuItemUseCase deleteUseCase;
    private final GetMenuItemQuery getQuery;
    private final ListMenuItemsQuery listQuery;
    private final MenuItemRepresentationAssembler assembler;

    public MenuItemController(
            CreateMenuItemUseCase createUseCase,
            UpdateMenuItemUseCase updateUseCase,
            DeleteMenuItemUseCase deleteUseCase,
            GetMenuItemQuery getQuery,
            ListMenuItemsQuery listQuery,
            MenuItemRepresentationAssembler assembler
    ) {
        this.createUseCase = createUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.getQuery = getQuery;
        this.listQuery = listQuery;
        this.assembler = assembler;
    }

    @PostMapping
    public EntityModel<MenuItemResponse> create(@RequestBody CreateMenuItemRequest req) {
        var item = createUseCase.create(MenuItemApiMapper.toCommand(req));
        return assembler.toModel(MenuItemApiMapper.toResponse(item));
    }

    @GetMapping("/{id}")
    public EntityModel<MenuItemResponse> get(@PathVariable("id") Long id) {
        var item = getQuery.get(id);
        return assembler.toModel(MenuItemApiMapper.toResponse(item));
    }

    @GetMapping
    public CollectionModel<EntityModel<MenuItemResponse>> list() {
        var items = listQuery.list().stream()
                .map(MenuItemApiMapper::toResponse)
                .map(assembler::toModel)
                .toList();

        return CollectionModel.of(
                items,
                linkTo(methodOn(MenuItemController.class).list()).withSelfRel()
        );
    }

    @PutMapping("/{id}")
    public EntityModel<MenuItemResponse> update(
            @PathVariable("id") Long id,
            @RequestBody UpdateMenuItemRequest req
    ) {
        var item = updateUseCase.update(MenuItemApiMapper.toCommand(id, req));
        return assembler.toModel(MenuItemApiMapper.toResponse(item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        deleteUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}

