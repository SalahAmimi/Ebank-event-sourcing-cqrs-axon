package org.sid.demoeventsourcingcqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.sid.demoeventsourcingcqrsaxon.enums.AccountStatus;

public record AccountDebitedEvent(String accountId, double amount, String currency) {

}
