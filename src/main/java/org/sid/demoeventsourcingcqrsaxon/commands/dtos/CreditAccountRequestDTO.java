package org.sid.demoeventsourcingcqrsaxon.commands.dtos;

public record CreditAccountRequestDTO(String accountId, double amount, String currency) {
}
