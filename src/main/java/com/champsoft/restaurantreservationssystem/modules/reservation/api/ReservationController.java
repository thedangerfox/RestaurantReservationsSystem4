package com.champsoft.restaurantreservationssystem.modules.reservation.api;

import com.champsoft.restaurantreservationssystem.modules.reservation.api.dto.*;
import com.champsoft.restaurantreservationssystem.modules.reservation.api.mapper.ReservationApiMapper;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.CreateReservationCommand;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.CreateReservationUseCase;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.PreOrderItemCommand;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.UpdateReservationCommand;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.service.ReservationCrudService;
import jakarta.validation.Valid;
import org.springframework.hateoas.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final CreateReservationUseCase orchestrator;
    private final ReservationCrudService crud;
    private final ReservationRepresentationAssembler assembler;

    public ReservationController(
            CreateReservationUseCase orchestrator,
            ReservationCrudService crud,
            ReservationRepresentationAssembler assembler
    ) {
        this.orchestrator = orchestrator;
        this.crud = crud;
        this.assembler = assembler;
    }

    @PostMapping
    public ResponseEntity<EntityModel<ReservationResponse>> create(
            @RequestBody @Valid CreateReservationRequest req
    ) {
        var command = new CreateReservationCommand(
                req.customerId(),
                req.tableId(),
                req.reservationTime(),
                req.partySize(),
                req.preOrderItems().stream()
                        .map(i -> new PreOrderItemCommand(i.itemId(), i.quantity()))
                        .toList()
        );

        var reservation = orchestrator.createReservation(command);
        var response = ReservationApiMapper.toResponse(reservation);

        return ResponseEntity.ok(assembler.toModel(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<ReservationResponse>> get(@PathVariable("id") Long id) {
        var reservation = crud.get(id);
        var response = ReservationApiMapper.toResponse(reservation);
        return ResponseEntity.ok(assembler.toModel(response));
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<ReservationResponse>>> list() {
        List<ReservationResponse> responses = crud.list().stream()
                .map(ReservationApiMapper::toResponse)
                .toList();

        return ResponseEntity.ok(assembler.toCollectionModel(responses));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<ReservationResponse>> update(
            @PathVariable Long id,
            @RequestBody @Valid UpdateReservationRequest req
    ) {
        var command = new UpdateReservationCommand(
                id,
                req.reservationTime(),
                req.partySize(),
                req.preOrderItems() == null ? List.of() :
                        req.preOrderItems().stream()
                                .map(i -> new PreOrderItemCommand(i.itemId(), i.quantity()))
                                .toList()
        );
        var reservation = crud.update(command);
        return ResponseEntity.ok(assembler.toModel(ReservationApiMapper.toResponse(reservation)));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<EntityModel<ReservationResponse>> cancel(@PathVariable("id") Long id) {
        var reservation = crud.cancel(id);
        var response = ReservationApiMapper.toResponse(reservation);
        return ResponseEntity.ok(assembler.toModel(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        crud.delete(id);
        return ResponseEntity.noContent().build();
    }
}
