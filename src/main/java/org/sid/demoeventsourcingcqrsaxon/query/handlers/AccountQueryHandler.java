package org.sid.demoeventsourcingcqrsaxon.query.handlers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.sid.demoeventsourcingcqrsaxon.query.dtos.AccountStatementResponseDTO;
import org.sid.demoeventsourcingcqrsaxon.query.entities.Account;
import org.sid.demoeventsourcingcqrsaxon.query.entities.AccountOperation;
import org.sid.demoeventsourcingcqrsaxon.query.queries.GetAccountStatementQuery;
import org.sid.demoeventsourcingcqrsaxon.query.queries.GetAllAccountsQuery;
import org.sid.demoeventsourcingcqrsaxon.query.queries.WatchEventQuery;
import org.sid.demoeventsourcingcqrsaxon.query.repository.AccountRepository;
import org.sid.demoeventsourcingcqrsaxon.query.repository.OperationRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@AllArgsConstructor
public class AccountQueryHandler {

    private AccountRepository accountRepository;
    private OperationRepository operationRepository;

    @QueryHandler
    public List<Account> on(GetAllAccountsQuery query){
        return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatementResponseDTO on(GetAccountStatementQuery query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatementResponseDTO(account, operations);
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query){
        return AccountOperation.builder().build();
    }
}
