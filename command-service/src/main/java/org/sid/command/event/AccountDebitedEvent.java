package org.sid.command.event;

import lombok.AllArgsConstructor;
import lombok.Data;


/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Data
public class AccountDebitedEvent {
    private String accountId;
    private  Double amount;
    private  String currency;

}