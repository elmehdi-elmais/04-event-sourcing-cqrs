package org.sid.command.aggregates;

import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.sid.command.command.ChangeAccountStatusCommand;
import org.sid.command.command.CreateAccountCommand;
import org.sid.command.command.CreditAccountCommand;
import org.sid.command.command.DebitAccountCommand;
import org.sid.command.enums.AccountStatus;
import org.sid.command.event.AccountChangedStatusEvent;
import org.sid.command.event.AccountCreatedEvent;
import org.sid.command.event.AccountCreditedEvent;
import org.sid.command.event.AccountDebitedEvent;
import org.springframework.stereotype.Component;

/**
 * @author EL Mehdi EL MAIS
 */
@Aggregate
 @Component
public class AccountAggregate {

    @AggregateIdentifier
    private String accountId;
    private double balance;
    private String currency;
    private AccountStatus status;
     public AccountAggregate() {
        // required by Axon
    }
    // Création : constructeur
    @CommandHandler
    public  AccountAggregate(CreateAccountCommand command) {
        if (command.getInitialBalance() <= 0) {
            throw new IllegalArgumentException("Initial balance must be >= 0");
        }
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getAccountId(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.CREATED
        ));
    }
    @EventSourcingHandler
     public void on(AccountCreatedEvent event) {
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.currency = event.getCurrency();
        this.status = event.getStatus();
    }


    @CommandHandler
    public  void handle(CreditAccountCommand command) {
         if (this.status != AccountStatus.ACTIVATED) {
             throw new RuntimeException("The account is not activated.");
         }
        if (command.getAmount() > this.balance) {
            throw new IllegalArgumentException("Amount must be greater than balance.");
        }
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getAccountId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }
    @EventSourcingHandler
    public void on(AccountCreditedEvent event) {
        this.accountId = event.getAccountId();
        this.balance = this.balance + event.getAmount();
        this.currency = event.getCurrency();
    }
    @CommandHandler
    public  void handle(DebitAccountCommand command) {
        if (command.getAmount() <= 0) {
            throw new IllegalArgumentException("Initial balance must be >= 0");
        }
        if (! this.status.equals(AccountStatus.ACTIVATED)) {
            throw new RuntimeException("The account is not activated.");
        }
        if (command.getAmount() >= this.balance) {}
        AggregateLifecycle.apply(new AccountDebitedEvent(
                command.getAccountId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event) {
        this.accountId = event.getAccountId();
        this.balance = this.balance - event.getAmount();
        this.currency = event.getCurrency();
    }
    @CommandHandler
    public  void handle(ChangeAccountStatusCommand command) {
        if (command.getStatus().equals(status)) {
            throw new IllegalArgumentException("Status is already in this state: "+command.getStatus());
        }
        AggregateLifecycle.apply(new AccountChangedStatusEvent(
                command.getAccountId(),
                command.getStatus()
        ));
    }
    @EventSourcingHandler
    public void on(AccountChangedStatusEvent event) {
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }
}
