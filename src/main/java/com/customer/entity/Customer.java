package com.customer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "customers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Version
    private Long version;
}

/*
Optimistic Locking - Best of Non Financial Transaction
1) No lock during read.
2) Both clients read same data
3) Conflict detected at update time. check version value. Implemented @version in entity class
4) One succeeds, one fails
5) Client retries with fresh data


Pessimistic Locking
1) Lock acquired immediately -  Best for financial
2) Other updates are blocked
3) No version checking, implemented in;

    Repository class: on method level
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM Customer c WHERE c.id = :id")

    Service class: on method, without this lock cannot be applied.
    @Transactional

4) Strong consistency
5) Risk of waiting / deadlock
* */