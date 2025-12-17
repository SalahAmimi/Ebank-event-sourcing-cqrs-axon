# Ebank-event-sourcing-cqrs-axon

**Ebank-event-sourcing-cqrs-axon** is an **event-driven banking application** built using **Spring Boot**, **Axon Framework**, **PostgreSQL**, and **Angular**. The application leverages **CQRS (Command Query Responsibility Segregation) + Event Sourcing** architecture with **Axon Server** to handle commands and events efficiently, ensuring scalability, reliability, and auditability.  

The Angular frontend provides **real-time visualization** of account balances, transactions, and movement history, offering an interactive and responsive user experience.

---

## Key Features

- **Event-Sourced Banking Operations:** All account transactions (deposits, withdrawals, transfers) are recorded as immutable events.  
- **CQRS Architecture:** Separation of command (write) and query (read) operations for better scalability and maintainability.  
- **Real-Time Dashboard:** Angular frontend updates account activity and balances in real time.  
- **REST API Documentation:** Integrated with **SpringDoc OpenAPI** for easy exploration and testing of APIs.  
- **Reactive Programming Support:** Utilizes **Project Reactor** for asynchronous, non-blocking operations.  
- **Database Flexibility:** Supports **PostgreSQL** for production and **H2** for development/testing.

---

## Technologies Used

- **Backend:** Java, Spring Boot, Axon Framework  
- **Frontend:** Angular  
- **Event Store:** Axon Server  
- **Database:** PostgreSQL, H2  
- **Documentation:** SpringDoc OpenAPI  
- **Reactive Support:** Project Reactor  
- **Containerization:** Docker & Docker Compose  

---
