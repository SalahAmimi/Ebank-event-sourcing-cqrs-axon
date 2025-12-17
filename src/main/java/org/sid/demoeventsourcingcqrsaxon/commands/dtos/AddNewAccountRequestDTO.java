package org.sid.demoeventsourcingcqrsaxon.commands.dtos;

public record AddNewAccountRequestDTO(double initialBalance, String currency) {
}
