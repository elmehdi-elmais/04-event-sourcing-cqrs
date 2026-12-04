package org.sid.command.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Getter
public class CreateAccountCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private double initialBalance;
    private String currency;
}
