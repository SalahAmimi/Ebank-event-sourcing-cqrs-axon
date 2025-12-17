package org.sid.demoeventsourcingcqrsaxon.commands.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.sid.demoeventsourcingcqrsaxon.commands.aggregates.AccountAggregate;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.AddAccountCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.CreditAccountCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.DebitAccountCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.UpdateAccountStatusCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.dtos.AddNewAccountRequestDTO;
import org.sid.demoeventsourcingcqrsaxon.commands.dtos.CreditAccountRequestDTO;
import org.sid.demoeventsourcingcqrsaxon.commands.dtos.DebitAccountRequestDTO;
import org.sid.demoeventsourcingcqrsaxon.commands.dtos.UpdateAccountStatusRequestDTO;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
//@CrossOrigin("*")
public class AccountCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;
    private AccountAggregate accountAggregate;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore, AccountAggregate accountAggregate){
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
        this.accountAggregate = accountAggregate;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO request){
        return commandGateway.send( new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request){
        return commandGateway.send( new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()

        ));
    }

    @PostMapping("/debit")
    public CompletableFuture<String> deditAccount(@RequestBody DebitAccountRequestDTO request){
        return commandGateway.send( new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()

        ));
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountStatusRequestDTO request){
        return commandGateway.send( new UpdateAccountStatusCommand(
                request.accountId(),
                request.status()

        ));
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();
    }

    @GetMapping("/accountAggregate")
    public AccountAggregate accountAggregate()
    {
        return  accountAggregate;
    }
}
