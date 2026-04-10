package com.champsoft.restaurantreservationssystem.modules.reservation.application.service;

import com.champsoft.restaurantreservationssystem.modules.reservation.application.exception.CrossContextValidationException;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.CreateReservationCommand;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.CreateReservationUseCase;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.PreOrderItemCommand;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.CustomerLookupPort;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.MenuItemValidationPort;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.ReservationRepositoryPort;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.TableAvailabilityPort;
import com.champsoft.restaurantreservationssystem.modules.reservation.domain.model.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservationOrchestrator implements CreateReservationUseCase {

    private final ReservationRepositoryPort repo;
    private final CustomerLookupPort customerPort;
    private final TableAvailabilityPort tablePort;
    private final MenuItemValidationPort menuPort;

    public ReservationOrchestrator(
            ReservationRepositoryPort repo,
            CustomerLookupPort customerPort,
            TableAvailabilityPort tablePort,
            MenuItemValidationPort menuPort
    ) {
        this.repo = repo;
        this.customerPort = customerPort;
        this.tablePort = tablePort;
        this.menuPort = menuPort;
    }

    @Override
    @Transactional
    public Reservation createReservation(CreateReservationCommand cmd) {

        // 1. Cross-context validation
        if (!customerPort.existsById(cmd.customerId())) {
            throw new CrossContextValidationException("Customer does not exist");
        }

        tablePort.ensureTableAvailable(
                cmd.tableId(),
                cmd.reservationTime(),
                cmd.partySize()
        );

        menuPort.validateMenuItems(
                cmd.preOrderItems().stream()
                        .map(PreOrderItemCommand::itemId)
                        .toList()
        );

        // 2. Build value objects
        var id = ReservationId.newId();
        var customer = new CustomerRef(cmd.customerId());
        var table = new TableRef(cmd.tableId());
        var time = new ReservationTime(cmd.reservationTime());
        var size = new PartySize(cmd.partySize());

        // 3. Build aggregate
        var reservation = new Reservation(
                id,
                customer,
                table,
                time,
                size
        );

        // 4. Add preorder items
        for (PreOrderItemCommand item : cmd.preOrderItems()) {
            reservation.addPreOrderItem(item.itemId(), item.quantity());
        }

        // 5. Save
        return repo.save(reservation);
    }
}
