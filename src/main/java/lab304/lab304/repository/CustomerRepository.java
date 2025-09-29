package lab304.lab304.repository;

import lab304.lab304.model.Customer;
import lab304.lab304.model.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findByCustomerName(String customerName);

    List<Customer> findByCustomerStatus (CustomerStatus customerStatus);

}
