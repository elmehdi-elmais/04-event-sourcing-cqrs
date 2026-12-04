package org.sid.command.dto;

/**
 * @author EL Mehdi EL MAIS
 */
public record CreateAccountRequestDTO(
        double initialBalance,
        String currency
        ) {
}
