# Banking System — Java

A menu-driven banking console built on a linked list of accounts.

## Features
- Accounts are nodes linked through `nextAccount`, created from a main menu.
- Account IDs are generated automatically from a counter starting at 1000.
- Search for an account by ID or by name.
- Each account has a password and a balance, with deposit and withdrawal limits enforced in code.
- A per-account menu handles deposits, withdrawals and balance display, with input validation.

## Build
```
javac BankSystem.java
java BankSystem
```
