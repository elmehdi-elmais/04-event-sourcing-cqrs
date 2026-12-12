package org.sid.queryservice.repositories;

import org.sid.queryservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author EL Mehdi EL MAIS
 */
public interface BankAccountRepository extends JpaRepository<BankAccount,  String> {
}
