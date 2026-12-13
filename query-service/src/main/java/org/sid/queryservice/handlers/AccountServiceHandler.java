package org.sid.queryservice.handlers;

import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.sid.event.AccountCreatedEvent;
import org.sid.event.AccountCreditedEvent;
import org.sid.queryservice.entities.AccountTransaction;
import org.sid.queryservice.entities.BankAccount;
import org.sid.queryservice.enums.TransactionType;
import org.sid.queryservice.repositories.AccountTransactionRepository;
import org.sid.queryservice.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author EL Mehdi EL MAIS
 */
@RequiredArgsConstructor
@Service
@Transactional
public class AccountServiceHandler {
    private final BankAccountRepository bankAccountRepository;
    private final AccountTransactionRepository accountTransactionRepository;

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        System.out.println("*****************Begin AccountCreatedEvent******************");
        BankAccount bankAccount = new BankAccount(
                event.getAccountId(),
                eventMessage.getTimestamp(),
                event.getInitialBalance(),
                event.getStatus(),
                event.getCurrency()
        );
        bankAccountRepository.save(bankAccount);
        System.out.println("*****************End AccountCreatedEvent******************");
    }


    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage){
        System.out.println("*****************Begin AccountCreatedEvent******************");
        BankAccount bankAccount = bankAccountRepository.findById(event.getAccountId()).get() ;
        bankAccount.setBalance(bankAccount.getBalance() + event.getAmount());
        bankAccountRepository.save(bankAccount);

        AccountTransaction accountTransaction = new AccountTransaction();
        accountTransaction.setId(eventMessage.getIdentifier());
        accountTransaction.setAmount(event.getAmount());
        accountTransaction.setType(TransactionType.CREDIT);
        accountTransaction.setTimestamp(eventMessage.getTimestamp());
        accountTransaction.setBankAccount(bankAccount);
        accountTransactionRepository.save(accountTransaction);
        System.out.println("*****************End AccountCreatedEvent******************");
    }
}
