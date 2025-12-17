package org.sid.demoeventsourcingcqrsaxon.query.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.sid.demoeventsourcingcqrsaxon.query.entities.Account;
import org.sid.demoeventsourcingcqrsaxon.query.entities.AccountOperation;

import java.util.List;

@AllArgsConstructor @Getter
public class AccountStatementResponseDTO{
    private Account account;
    private List<AccountOperation> operations;
}
