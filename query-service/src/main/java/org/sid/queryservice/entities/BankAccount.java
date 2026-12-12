package org.sid.queryservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;

import java.time.Instant;

/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Entity
public class BankAccount {
    @Id
    private String accountId;
    private Instant createdAt;
    private double balance;
    @Enumerated
    private AccountStatus status;
    private String currency;
}
