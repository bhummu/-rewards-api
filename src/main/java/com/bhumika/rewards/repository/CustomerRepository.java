package com.bhumika.rewards.repository;

import com.bhumika.rewards.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for Customer entity.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}