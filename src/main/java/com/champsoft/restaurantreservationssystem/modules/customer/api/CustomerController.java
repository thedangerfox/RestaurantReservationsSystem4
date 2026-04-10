package com.champsoft.restaurantreservationssystem.modules.customer.api;

import com.champsoft.restaurantreservationssystem.modules.customer.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.customer.api.mapper.CustomerApiMapper;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.*;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CreateCustomerUseCase createUseCase;
    private final UpdateCustomerUseCase updateUseCase;
    private final DeleteCustomerUseCase deleteUseCase;
    private final GetCustomerQuery getQuery;
    private final ListCustomersQuery listQuery;
    private final CustomerRepresentationAssembler assembler;

    public CustomerController(
            CreateCustomerUseCase createUseCase,
            UpdateCustomerUseCase updateUseCase,
            DeleteCustomerUseCase deleteUseCase,
            GetCustomerQuery getQuery,
            ListCustomersQuery listQuery,
            CustomerRepresentationAssembler assembler
    ) {
        this.createUseCase = createUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.getQuery = getQuery;
        this.listQuery = listQuery;
        this.assembler = assembler;
    }

    @PostMapping
    public EntityModel<CustomerResponse> create(@RequestBody CreateCustomerRequest req) {
        var customer = createUseCase.create(CustomerApiMapper.toCommand(req));
        return assembler.toModel(CustomerApiMapper.toResponse(customer));
    }

    @GetMapping("/{id}")
    public EntityModel<CustomerResponse> get(@PathVariable("id") Long id) {
        var customer = getQuery.get(id);
        return assembler.toModel(CustomerApiMapper.toResponse(customer));
    }

    @GetMapping
    public CollectionModel<EntityModel<CustomerResponse>> list() {
        var customers = listQuery.list().stream()
                .map(CustomerApiMapper::toResponse)
                .map(assembler::toModel)
                .toList();

        return CollectionModel.of(
                customers,
                linkTo(methodOn(CustomerController.class).list()).withSelfRel()
        );
    }

    @PutMapping("/{id}")
    public EntityModel<CustomerResponse> update(
            @PathVariable("id") Long id,
            @RequestBody UpdateCustomerRequest req
    ) {
        var customer = updateUseCase.update(CustomerApiMapper.toCommand(id, req));
        return assembler.toModel(CustomerApiMapper.toResponse(customer));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        deleteUseCase.delete(id);
    }
}
