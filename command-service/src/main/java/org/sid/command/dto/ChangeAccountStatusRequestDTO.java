package org.sid.command.dto;

import org.sid.command.enums.AccountStatus;

/**
 * @author EL Mehdi EL MAIS
 */
public record ChangeAccountStatusRequestDTO(
        String accountId,
         AccountStatus status
        ) {
}
