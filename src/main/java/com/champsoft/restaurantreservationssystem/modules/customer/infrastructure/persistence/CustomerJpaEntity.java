package com.champsoft.restaurantreservationssystem.modules.customer.infrastructure.persistence;

import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.CustomerStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class CustomerJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "full_name")
    public String fullName;

    public String phone;

    @Enumerated(EnumType.STRING)
    public CustomerStatus status;
}
