package org.sid.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AccountCreditedEvent {
    private String accountId;
    private  Double amount;
    private  String currency;

}