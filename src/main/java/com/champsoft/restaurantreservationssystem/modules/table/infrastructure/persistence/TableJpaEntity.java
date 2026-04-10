package com.champsoft.restaurantreservationssystem.modules.table.infrastructure.persistence;

import com.champsoft.restaurantreservationssystem.modules.table.domain.model.TableStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_tables")
public class TableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "table_number")
    public Integer tableNumber;

    public Integer capacity;

    @Enumerated(EnumType.STRING)
    public TableStatus status;
}
