package org.sid.demoeventsourcingcqrsaxon.query.repository;

import org.sid.demoeventsourcingcqrsaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
