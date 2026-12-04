package org.sid.command.dto;

/**
 * @author EL Mehdi EL MAIS
 */
public record CreditAccountRequestDTO(
        String accountId,
        Double amount,
        String currency
        ) {
}
