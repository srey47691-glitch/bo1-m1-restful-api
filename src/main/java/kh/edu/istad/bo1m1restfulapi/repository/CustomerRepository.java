package kh.edu.istad.bo1m1restfulapi.repository;

import kh.edu.istad.bo1m1restfulapi.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
