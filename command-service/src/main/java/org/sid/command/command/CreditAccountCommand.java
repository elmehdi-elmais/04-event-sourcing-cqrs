package org.sid.command.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Getter
public class CreditAccountCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private Double amount;
    private String currency;
}
