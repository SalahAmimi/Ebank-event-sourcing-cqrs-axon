package org.sid.demoeventsourcingcqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.sid.demoeventsourcingcqrsaxon.enums.AccountStatus;

public record AccountStatusUpdatedEvent(String accountId, AccountStatus status){
}
