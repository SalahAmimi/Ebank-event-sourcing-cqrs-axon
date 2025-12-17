package org.sid.demoeventsourcingcqrsaxon.query.handlers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.sid.demoeventsourcingcqrsaxon.enums.OperationType;
import org.sid.demoeventsourcingcqrsaxon.events.*;
import org.sid.demoeventsourcingcqrsaxon.query.dtos.AccountEvent;
import org.sid.demoeventsourcingcqrsaxon.query.entities.Account;
import org.sid.demoeventsourcingcqrsaxon.query.entities.AccountOperation;
import org.sid.demoeventsourcingcqrsaxon.query.repository.AccountRepository;
import org.sid.demoeventsourcingcqrsaxon.query.repository.OperationRepository;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class AccountEventHandler {

    private AccountRepository accountRepository;
    private OperationRepository operationRepository;
    private QueryUpdateEmitter queryUpdateEmitter;

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        log.info("========================= Query Side: AccountCreatedEvent Received =================");
        Account account = Account.builder()
                .id(event.accountId())
                .balance(event.initialBalance())
                .createdAt(eventMessage.getTimestamp())
                .currency(event.currency())
                .status(event.status())
                .build();
        accountRepository.save(account);
        AccountEvent accountEvent = AccountEvent.builder()
                .type(event.getClass().getSimpleName())
                .accountId(account.getId())
                .balance(account.getBalance())
                .amount(event.initialBalance())
                .status(account.getStatus().toString())
                .build();
        queryUpdateEmitter.emit(e->true, accountEvent);
    }

    @EventHandler
    public void on(AccountActivatedEvent event){
        log.info("========================= Query Side: AccountActivatedEvent Received =================");
        Account account = accountRepository.findById(event.accountId()).get();
        account.setStatus(event.status());
        accountRepository.save(account);

        AccountEvent accountEvent = AccountEvent.builder()
                .type(event.getClass().getSimpleName())
                .accountId(account.getId())
                .balance(account.getBalance())
                .amount(0)
                .status(account.getStatus().toString())
                .build();
        queryUpdateEmitter.emit(e->true, accountEvent);
    }

    @EventHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("========================= Query Side: AccountStatusUpdatedEvent Received =================");
        Account account = accountRepository.findById(event.accountId()).get();
        account.setStatus(event.status());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage eventMessage){
        log.info("========================= Query Side: AccountDebitedEvent Received =================");
        Account account = accountRepository.findById(event.accountId()).get();
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.amount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.DEBIT)
                .currency(event.currency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        account.setBalance(account.getBalance() - accountOperation.getAmount());
        accountRepository.save(account);

        queryUpdateEmitter.emit(e->true,accountOperation);
//
//        AccountEvent accountEvent = AccountEvent.builder()
//                .type(event.getClass().getSimpleName())
//                .accountId(account.getId())
//                .balance(account.getBalance())
//                .amount(event.amount())
//                .status(account.getStatus().toString())
//                .build();
//        queryUpdateEmitter.emit(e->true, accountEvent);

    }


    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage){
        log.info("========================= Query Side: AccountCreditedEvent Received =================");
        Account account = accountRepository.findById(event.accountId()).get();
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.amount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.CREDIT)
                .currency(event.currency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        account.setBalance(account.getBalance() + accountOperation.getAmount());
        accountRepository.save(account);
        queryUpdateEmitter.emit(e->true,accountOperation);
//
//        AccountEvent accountEvent = AccountEvent.builder()
//                .type(event.getClass().getSimpleName())
//                .accountId(account.getId())
//                .balance(account.getBalance())
//                .amount(event.amount())
//                .status(account.getStatus().toString())
//                .build();
//        queryUpdateEmitter.emit(e->true, accountEvent);
    }
}
