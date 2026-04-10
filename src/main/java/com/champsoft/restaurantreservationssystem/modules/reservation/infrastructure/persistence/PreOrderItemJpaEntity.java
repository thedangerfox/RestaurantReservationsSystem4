package com.champsoft.restaurantreservationssystem.modules.reservation.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "pre_order_items")
public class PreOrderItemJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public Long itemId;
    public int quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id")
    public ReservationJpaEntity reservation;
}
