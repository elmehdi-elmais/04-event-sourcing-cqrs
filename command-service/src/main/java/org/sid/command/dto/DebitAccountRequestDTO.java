package org.sid.command.dto;

/**
 * @author EL Mehdi EL MAIS
 */
public record DebitAccountRequestDTO(
        String accountId,
        double amount,
        String currency
        ) {
}
