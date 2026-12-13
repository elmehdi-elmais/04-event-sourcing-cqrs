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
public class AccountDebitedEvent {
    private String accountId;
    private  Double amount;
    private  String currency;

}