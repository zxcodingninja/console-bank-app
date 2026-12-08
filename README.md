# Console Bank App

A Java console banking application built step-by-step to practice core Java and OOP principles.

## Features
- **Account Opening & Tiers:** Automatic tier assignment (`Bronze`, `Silver`, `Gold`, `Platinum`) and VIP welcome bonus calculation.
- **Account Types:** `CheckingAccount`, `SavingsAccount` (with minimum balance protection), and `PremiumSavingsAccount` (with cashback rewards).
- **Plans Comparison:** Polymorphic 1-year profit comparison across account types before opening.
- **Banking Operations:** Deposit (with optional transaction description), withdraw, balance check, compound interest projection, and loan eligibility check.

## Java & OOP Concepts Applied
- **Encapsulation & Immutability:** `private`/`protected` fields, getters/setters, and `record` (`LoanApplication`) for immutable data transfer.
- **Inheritance & Sealed Hierarchy:** `abstract sealed class BankAccount` permitting `CheckingAccount` and `SavingsAccount`, extended by `final class PremiumSavingsAccount`.
- **Polymorphism & Pattern Matching:** Dynamic method dispatch (`calculateAnnualProfit`, `withdraw`), polymorphic arrays, and pattern-matching `instanceof`.
- **Abstraction:** Abstract base class `BankAccount` enforcing `getAccountCategory()` across concrete account types.

## How to Run
1. Open the project in IntelliJ IDEA (Java 17+).
2. Run `bank.BankApp#main`.