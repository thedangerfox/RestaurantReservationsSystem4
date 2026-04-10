package com.champsoft.restaurantreservationssystem.modules.customer.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.champsoft.restaurantreservationssystem.modules.customer.application.exception.CustomerNotFoundException;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.CreateCustomerCommand;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.CreateCustomerUseCase;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.DeleteCustomerUseCase;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.GetCustomerQuery;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.ListCustomersQuery;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.UpdateCustomerCommand;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.in.UpdateCustomerUseCase;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.out.CustomerRepositoryPort;
import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.Customer;
import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.CustomerId;
import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.CustomerName;
import com.champsoft.restaurantreservationssystem.modules.customer.domain.model.CustomerPhone;

@Service
public class CustomerCrudService implements
        CreateCustomerUseCase,
        UpdateCustomerUseCase,
        DeleteCustomerUseCase,
        GetCustomerQuery,
        ListCustomersQuery {

    private final CustomerRepositoryPort repo;

    public CustomerCrudService(CustomerRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public Customer create(CreateCustomerCommand cmd) {
        var customer = new Customer(
                new CustomerId(null),
                new CustomerName(cmd.fullName()),
                new CustomerPhone(cmd.phone())
        );
        return repo.save(customer);
    }

    @Override
    @Transactional
    public Customer update(UpdateCustomerCommand cmd) {
        var customer = repo.findById(cmd.id())
                .orElseThrow(() -> new CustomerNotFoundException(cmd.id()));

        customer.update(
                new CustomerName(cmd.fullName()),
                new CustomerPhone(cmd.phone())
        );

        return repo.save(customer);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (repo.findById(id).isEmpty()) {
            throw new CustomerNotFoundException(id);
        }
        repo.deleteById(id);
    }

    @Override
    public Customer get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @Override
    public List<Customer> list() {
        return repo.findAll();
    }
}
