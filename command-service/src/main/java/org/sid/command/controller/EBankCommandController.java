package org.sid.command.controller;

import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.sid.command.command.ChangeAccountStatusCommand;
import org.sid.command.command.CreateAccountCommand;
import org.sid.command.command.CreditAccountCommand;
import org.sid.command.command.DebitAccountCommand;
import org.sid.command.dto.ChangeAccountStatusRequestDTO;
import org.sid.command.dto.CreateAccountRequestDTO;
import org.sid.command.dto.CreditAccountRequestDTO;
import org.sid.command.dto.DebitAccountRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

/**
 * @author EL Mehdi EL MAIS
 */
@RequestMapping("/commande/accounts")
@RestController
@RequiredArgsConstructor
public class EBankCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createAccount(@RequestBody CreateAccountRequestDTO createAccountRequestDTO){
        CompletableFuture<String> response = commandGateway.send(
                new CreateAccountCommand(
                        UUID.randomUUID().toString(),
                        createAccountRequestDTO.initialBalance(),
                        createAccountRequestDTO.currency()
                )
        );
        return response;
    }
    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO creditAccountRequestDTO){

        CompletableFuture<String> response = commandGateway.send(
                new CreditAccountCommand(
                        creditAccountRequestDTO.accountId(),
                        creditAccountRequestDTO.amount(),
                        creditAccountRequestDTO.currency()
                )
        ).thenApply(result -> "Account Credited");
        return response;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO debitAccountRequestDTO){
        CompletableFuture<String> response = commandGateway.send(
                new DebitAccountCommand(
                        debitAccountRequestDTO.accountId(),
                        debitAccountRequestDTO.amount(),
                        debitAccountRequestDTO.currency()
                )
        );
        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exceptionHandler(Exception e){
        return e.getMessage();

    }
    @GetMapping("/eventStore/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();
    }

    @PostMapping("/changeStatus")
    public CompletableFuture<ResponseEntity<String>>  changeStatus(@RequestBody ChangeAccountStatusRequestDTO changeAccountStatusRequestDTO){
        CompletableFuture<ResponseEntity<String>> response = commandGateway.send(
                new ChangeAccountStatusCommand(
                        changeAccountStatusRequestDTO.accountId(),
                        changeAccountStatusRequestDTO.status()
                )
        ).thenApply(
                result -> ResponseEntity.ok("Account Changed Status")
        ).exceptionally(ex -> ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Échec du changement de statut : " + ex.getCause().getMessage()));
        return response;
    }
}
