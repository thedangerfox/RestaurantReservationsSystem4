package com.champsoft.restaurantreservationssystem.modules.reservation.infrastructure.acl;

import com.champsoft.restaurantreservationssystem.modules.reservation.application.port.out.CustomerLookupPort;
import com.champsoft.restaurantreservationssystem.modules.customer.application.port.out.CustomerRepositoryPort;
import org.springframework.stereotype.Component;

@Component
class CustomerLookupAcl implements CustomerLookupPort {

    private final CustomerRepositoryPort customerRepository;

    public CustomerLookupAcl(CustomerRepositoryPort customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public boolean existsById(Long customerId) {
        return customerRepository.findById(customerId).isPresent();
    }
}
