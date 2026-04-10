package com.champsoft.restaurantreservationssystem.modules.reservation.infrastructure.persistence;


import com.champsoft.restaurantreservationssystem.modules.reservation.domain.model.ReservationStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reservations")
public class ReservationJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public Long customerId;
    public Long tableId;
    public LocalDateTime reservationTime;
    public int partySize;

    @Enumerated(EnumType.STRING)
    public ReservationStatus status;

    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<PreOrderItemJpaEntity> preOrderItems = new ArrayList<>();
}
