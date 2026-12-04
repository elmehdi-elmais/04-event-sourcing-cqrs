package org.sid.command.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.sid.command.enums.AccountStatus;


/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Data
public class AccountCreditedEvent {
    private String accountId;
    private  Double amount;
    private  String currency;

}