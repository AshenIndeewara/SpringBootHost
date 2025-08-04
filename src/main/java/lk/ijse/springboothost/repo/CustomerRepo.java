package lk.ijse.springboothost.repo;

import lk.ijse.springboothost.entity.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepo extends CrudRepository<Customer, Integer > {
}
