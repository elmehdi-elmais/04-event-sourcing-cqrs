package org.sid.command.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.sid.command.enums.AccountStatus;


/**
 * @author EL Mehdi EL MAIS
 */
@AllArgsConstructor
@Data
public class AccountChangedStatusEvent {
    private String accountId;
    private AccountStatus status;

}