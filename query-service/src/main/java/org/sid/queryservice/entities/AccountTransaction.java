package org.sid.queryservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;
import org.sid.queryservice.enums.TransactionType;

import java.time.Instant;

/**
 * @author EL Mehdi EL MAIS
 */
@Entity
@Setter
@Getter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountTransaction {
    @Id
    private String id;
    private Instant timestamp;
    private Double amount;
    @Enumerated
    private TransactionType type;
    @ManyToOne
    private BankAccount bankAccount;

}
