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

## Build and test

Requires JDK 23 and Maven.

```sh
mvn clean verify
java -cp target/classes org.example.Main
```

The foundation update aligns exception constructors, replaces the missing Admin demo reference with Employee, and adds JUnit tests and CI. Build verification is pending until CI runs.

## Engineering roadmap

| Priority | Improvement |
| --- | --- |
| 1 | Restore compilation and add automated unit tests |
| 2 | BigDecimal account amounts and explicit scale policy (implemented; CI pending) |
| 3 | Validate account amounts and initial balances (implemented; CI pending) |
| 4 | Make transfers atomic and expose failures to callers |
| 5 | Add persistence, concurrency controls and safe audit logging |
| 6 | Add CI and document invariants |

## Monetary policy

Account amounts use BigDecimal with two decimal places and reject excess precision rather than rounding. This is a single unspecified currency prototype, not a multi-currency model. Customer balances are derived from the account rather than duplicated. Employee salary remains outside this migration. Transfers are not atomic or concurrency-safe yet.

## Scope and limitations

This is a learning prototype, not a production banking system. It uses in-memory state and BigDecimal account balances, has no transactional persistence or authentication, and does not guarantee atomic transfers. Console logging currently includes customer identifiers; use synthetic data only. No real financial transactions should be processed with this code.

## Technology

Java 23 · Maven · Object-oriented programming · Interfaces · Domain exceptions
