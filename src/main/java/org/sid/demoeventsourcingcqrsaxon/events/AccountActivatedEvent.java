package org.sid.demoeventsourcingcqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.sid.demoeventsourcingcqrsaxon.enums.AccountStatus;


public record AccountActivatedEvent(String accountId, AccountStatus status) {

}
