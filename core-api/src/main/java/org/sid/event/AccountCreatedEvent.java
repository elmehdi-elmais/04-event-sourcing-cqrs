package org.sid.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.sid.enums.AccountStatus;

/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AccountCreatedEvent {
    private String accountId;
    private  Double initialBalance;
    private  String currency;
    private AccountStatus status;

}
