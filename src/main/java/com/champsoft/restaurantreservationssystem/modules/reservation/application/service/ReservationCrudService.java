package com.champsoft.restaurantreservationssystem.modules.reservation.application.service;


import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.in.UpdateReservationCommand;
import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.ReservationRepositoryPort;
import com.champsoft.restaurantreservationssystem.modules.reservation.domain.exception.ReservationNotFoundException;
import com.champsoft.restaurantreservationssystem.modules.reservation.domain.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservationCrudService {

    private final ReservationRepositoryPort repo;

    public ReservationCrudService(ReservationRepositoryPort repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public Reservation get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Reservation> list() {
        return repo.findAll();
    }

    @Transactional
    public Reservation update(UpdateReservationCommand cmd) {
        var reservation = get(cmd.id());
        var newItems = cmd.preOrderItems() == null ? List.<PreOrderItem>of() :
                cmd.preOrderItems().stream()
                        .map(i -> new PreOrderItem(i.itemId(), new PreOrderQuantity(i.quantity())))
                        .toList();
        reservation.update(
                new ReservationTime(cmd.reservationTime()),
                new PartySize(cmd.partySize()),
                newItems
        );
        return repo.save(reservation);
    }

    @Transactional
    public Reservation cancel(Long id) {
        var reservation = get(id);
        reservation.cancel();
        return repo.save(reservation);
    }

    @Transactional
    public void delete(Long id) {
        get(id); // ensures it exists
        repo.deleteById(id);
    }
}
