package org.sid.queryservice.handlers;

import lombok.RequiredArgsConstructor;
import org.sid.queryservice.entities.AccountTransaction;
import org.sid.queryservice.entities.BankAccount;
import org.sid.queryservice.repositories.BankAccountRepository;

/**
 * @author EL Mehdi EL MAIS
 */
@RequiredArgsConstructor
public class AccountServiceHandler {
    private final BankAccountRepository bankAccountRepository;
    private final AccountTransaction accountTransaction;

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        BankAccount bankAccount = new BankAccount(
                event.getAccountId(),
                eventMessage.getTimestamp(),
                event.getInitialBalance(),
                event.getStatus(),
                event.getCurrency()
        );
        bankAccountRepository.save(bankAccount);
    }
}
