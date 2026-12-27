# Bank Management System

![Bank Management — Java object-oriented banking prototype](docs/branding/hero.svg)

An educational Java project exploring object-oriented modeling of customers, bank accounts and basic money movement. Part of [Aida Kabiri's engineering portfolio](https://github.com/Ayda8).

## Domain model

```mermaid
flowchart LR
  Main --> BankSystem
  BankSystem --> Customer
  Customer --> BankAccount
  BankAccount --> BankActions
  BankSystem --> AccountManager
  BankSystem --> AdvancedBankLogger
  BankAccount --> BankException
```

## Implemented in source

- Customer registration, lookup and removal in memory.
- Account opening, deposits and withdrawals.
- Transfer validation for missing accounts, same-customer transfers, non-positive amounts and insufficient funds.
- Domain-specific exceptions, error codes and console logging.
- User and employee modeling.

## Build status

The Maven configuration targets Java 23. The current entry point references an `Admin` class absent from the repository tree, so the project is not currently build-ready. Compilation has not been independently run for this documentation update.

Once the missing class and any remaining compilation errors are resolved, the intended commands are:

```sh
mvn clean package
java -cp target/classes org.example.Main
```

## Engineering roadmap

| Priority | Improvement |
| --- | --- |
| 1 | Restore compilation and add automated unit tests |
| 2 | Replace floating-point money with BigDecimal and explicit rounding |
| 3 | Validate initial balances and non-finite amounts |
| 4 | Make transfers atomic and expose failures to callers |
| 5 | Add persistence, concurrency controls and safe audit logging |
| 6 | Add CI and document invariants |

## Scope and limitations

This is a learning prototype, not a production banking system. It uses in-memory state and double balances, has no transactional persistence or authentication, and does not guarantee atomic transfers. Console logging currently includes customer identifiers; use synthetic data only. No real financial transactions should be processed with this code.

## Technology

Java 23 · Maven · Object-oriented programming · Interfaces · Domain exceptions
