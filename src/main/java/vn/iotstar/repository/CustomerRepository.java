package vn.iotstar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}