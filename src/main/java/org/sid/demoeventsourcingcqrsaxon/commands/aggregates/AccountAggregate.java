package org.sid.demoeventsourcingcqrsaxon.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.AddAccountCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.CreditAccountCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.DebitAccountCommand;
import org.sid.demoeventsourcingcqrsaxon.commands.commands.UpdateAccountStatusCommand;
import org.sid.demoeventsourcingcqrsaxon.enums.AccountStatus;
import org.sid.demoeventsourcingcqrsaxon.events.*;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private AccountStatus status;

    public AccountAggregate(){
        log.info("Account Aggregate Created");
        // required for Axon
    }

    @CommandHandler
    public AccountAggregate(AddAccountCommand command){
        log.info("############### AddAccountCommand received ############### " );
        if(command.getInitialBalance() <= 0) throw new IllegalArgumentException("Balance must be positive");
        AggregateLifecycle.apply( new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                AccountStatus.CREATED,
                command.getCurrency()
        ));
        AggregateLifecycle.apply( new AccountActivatedEvent(
                command.getId(),
                AccountStatus.ACTIVATED
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("############### AccountCreatedEvent occured ############### " );
        this.accountId = event.accountId();
        this.balance = event.initialBalance();
        this.status = event.status();
    }

    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("############### CreditAccountCommand received ############### " );
        if(!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("The account "+command.getId()+" is not activated");
        if(command.getAmount() <= 0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply( new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("############### AccountCreditedEvent occured ############### " );
        this.accountId = event.accountId();
        this.balance += event.amount();
    }

    @EventSourcingHandler
    public void on(AccountActivatedEvent event){
        log.info("############### AccountActivatedEvent occured ############### " );
        this.accountId = event.accountId();
        this.status = event.status();
    }

    @CommandHandler
    public void handle(DebitAccountCommand command){
        log.info("############### DebitAccountCommand received ############### " );
        if(!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("The account "+command.getId()+" is not activated");
        if(this.balance < command.getAmount()) throw new RuntimeException("Balance not sufficient exception ");
        if(command.getAmount() <= 0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply( new AccountDebitedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("############### AccountDebitedEvent occured ############### " );
        this.accountId = event.accountId();
        this.balance -= event.amount();
    }

    @CommandHandler
    public void handle(UpdateAccountStatusCommand command){
        log.info("############### UpdateAccountStatusCommand received ############### " );
        if(command.getStatus() == status) throw new RuntimeException("This account "+command.getId()+" is already on "+command.getStatus());
        AggregateLifecycle.apply( new AccountStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("############### AccountStatusUpdatedEvent occured ############### " );
        this.status = event.status();
    }
}
