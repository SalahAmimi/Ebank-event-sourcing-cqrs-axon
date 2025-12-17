package org.sid.demoeventsourcingcqrsaxon.commands.dtos;

import org.sid.demoeventsourcingcqrsaxon.enums.AccountStatus;

public record UpdateAccountStatusRequestDTO(String accountId, AccountStatus status) {
}
