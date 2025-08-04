package lk.ijse.springboothost.service.impl;

import lk.ijse.springboothost.entity.Customer;
import lk.ijse.springboothost.repo.CustomerRepo;
import lk.ijse.springboothost.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerImpl implements CustomerService {
    private final CustomerRepo customerRepo;

    @Override
    public Customer saveCustomer(Customer customer) {
        return customerRepo.save(customer);
    }
}
