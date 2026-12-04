package org.sid.command.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.sid.command.enums.AccountStatus;

/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Getter
public class ChangeAccountStatusCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private AccountStatus status;
}
