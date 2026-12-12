package org.sid.queryservice.repositories;

import org.sid.queryservice.entities.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author EL Mehdi EL MAIS
 */
public interface AccountTransactionRepository extends JpaRepository<AccountTransaction, Long> {
}
