package com.champsoft.restaurantreservationssystem.modules.customer.infrastructure.persistence;

import com.champsoft.restaurantreservationssystem.modules.customer.application.port.out.CustomerRepositoryPort;
import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.Customer;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JpaCustomerRepositoryAdapter implements CustomerRepositoryPort {

    private final SpringDataCustomerRepository jpa;

    public JpaCustomerRepositoryAdapter(SpringDataCustomerRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Customer save(Customer customer) {
        var entity = CustomerMapper.toEntity(customer);
        var saved = jpa.save(entity);
        return CustomerMapper.toDomain(saved);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return jpa.findById(id).map(CustomerMapper::toDomain);
    }

    @Override
    public List<Customer> findAll() {
        return jpa.findAll().stream()
                .map(CustomerMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}
