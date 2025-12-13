package com.customer.repository;

import com.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

}

/*Extending JpaRepository provides a runtime-generated implementation with full
CRUD support. Spring Data JPA derives field-specific queries by parsing method
names and converting them into JPQL executed via the EntityManager.*/
