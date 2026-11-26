<div align="center">

# ☕ Java OOP: Object-Oriented Programming Projects

**Five Java projects that build up the four pillars of OOP step by step, each with automated tests.**

[![tests](https://github.com/Alishadi26/java-oop/actions/workflows/tests.yml/badge.svg)](https://github.com/Alishadi26/java-oop/actions/workflows/tests.yml)
![Java 21](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Projects](https://img.shields.io/badge/projects-5-3fb950)
![Checks](https://img.shields.io/badge/test%20checks-48-3fb950)

</div>

---

## 📌 About

I wrote these while taking **Object-Oriented Programming** in the Computer Science program at the **Arab Academy for Science, Technology & Maritime Transport (AASTMT)**. Each project adds new ideas on top of the previous one: it starts with a single class and ends with a small system of abstract classes, interfaces, exceptions and collections working together.

Every project has a runnable `Main.java` demo and a `Tests.java` file. GitHub Actions compiles and runs all the tests on every push.

---

## 📚 Table of Contents
- [Projects at a glance](#-projects-at-a-glance)
- [The four pillars: where each one appears](#-the-four-pillars-where-each-one-appears)
- [01 · Quadratic Equations](#01--quadratic-equations)
- [02 · Account Class](#02--account-class-liang-97)
- [03 · Bank System](#03--bank-system)
- [04 · Shapes & Polymorphism](#04--shapes--polymorphism)
- [05 · Library Management](#05--library-management)
- [Run it yourself](#-run-it-yourself)
- [What I learned](#-what-i-learned)

---

## 🗂 Projects at a glance

| # | Project | Key concepts | Tests |
|---|---|---|---|
| 01 | [Quadratic Equations](01-quadratic-equations/) | Classes, constructors, getters, validation | 6 ✅ |
| 02 | [Account Class](02-account-class/) | Encapsulation, `static` fields, defensive copies | 6 ✅ |
| 03 | [Bank System](03-bank-system/) | **Abstraction, inheritance, polymorphism**, checked exceptions, records | 13 ✅ |
| 04 | [Shapes & Polymorphism](04-shapes-polymorphism/) | Abstract classes vs **interfaces**, `Comparable`, pattern matching | 10 ✅ |
| 05 | [Library Management](05-library-management/) | Composition, enums, `java.time`, **Streams**, business rules | 13 ✅ |

---

## 🏛 The four pillars: where each one appears

| Pillar | Where to look |
|---|---|
| **Encapsulation** | `Account` balance can only change through `deposit` / `withdraw`. `BankAccount.getHistory()` returns a read-only list. `Book.setAvailable` is package-private so that only `Library` can call it. |
| **Abstraction** | `BankAccount`, `Shape` and `Member` are abstract classes that define *what* every subtype must do, not *how*. |
| **Inheritance** | `CheckingAccount` / `SavingsAccount` extend `BankAccount`. `Square` extends `Rectangle`. `Student` / `Staff` extend `Member`. |
| **Polymorphism** | `bank.runMonthEnd()` calls each account's own `monthEnd()`. `Collections.sort(shapes)` compares any mix of shapes. `if (s instanceof Resizable r)` resizes only the shapes that support it. |

---

## 01 · Quadratic Equations

Models `ax² + bx + c = 0` and computes the discriminant and real roots.

```
Enter a, b, c: 1 -3 2
Equation: 1.00x² -3.00x +2.00 = 0
The roots are 2.0000 and 1.0000
```

- Rejects `a = 0` with an `IllegalArgumentException`, since that would be a linear equation
- Reports how many real roots there are (2, 1 or 0) based on the discriminant

## 02 · Account Class (Liang 9.7)

Based on Exercise 9.7 in *Introduction to Java Programming* (Y. Daniel Liang).

```
Account ID:       1122
Balance:          $20,500.00
Monthly interest: $76.88
```

- `annualInterestRate` is **static**, so one rate is shared by every account
- `getDateCreated()` returns a **defensive copy**, so callers can't change the account's internal date
- Overdrafts and negative amounts are rejected

## 03 · Bank System

A small banking system with two account types, transfers, transaction history and month-end processing.

```mermaid
classDiagram
    class BankAccount {
        <<abstract>>
        -int number
        -String owner
        -double balance
        -List~Transaction~ history
        +deposit(amount)
        +withdraw(amount) throws InsufficientFundsException
        +transferTo(target, amount)
        #availableToWithdraw()* double
        +monthEnd()* void
    }
    class CheckingAccount {
        -double overdraftLimit
        +monthEnd() charges overdraft fee
    }
    class SavingsAccount {
        -double annualRatePercent
        +monthEnd() pays interest
    }
    class Bank {
        -Map~Integer, BankAccount~ accounts
        +open(account)
        +transfer(from, to, amount)
        +runMonthEnd()
        +totalDeposits()
    }
    class Transaction {
        <<record>>
        Type type
        double amount
        double balanceAfter
    }
    BankAccount <|-- CheckingAccount
    BankAccount <|-- SavingsAccount
    Bank o-- BankAccount
    BankAccount *-- Transaction
```

**Design decisions**
- `withdraw()` is written **once** in the base class and relies on each subclass's `availableToWithdraw()`: the balance plus the overdraft limit for checking, the balance alone for savings (the *template method* pattern).
- `InsufficientFundsException` is a **checked** exception, so the compiler forces callers to handle a failed withdrawal.
- Transfers are **atomic**: the balance is checked before either account changes, and a test confirms that the total money in the bank stays the same.
- `Transaction` is a Java **record**: immutable, with `equals` and `toString` generated automatically.

```
Insufficient funds: short by $42000.00

=== Nile Bank ===
#1001 Savings   Sara         $  8,040.00
#1000 Checking  Ali          $  1,700.00
Total deposits: $9,740.00
```

## 04 · Shapes & Polymorphism

```mermaid
classDiagram
    class Shape {
        <<abstract>>
        +area()* double
        +perimeter()* double
        +compareTo(Shape) int
    }
    class Resizable {
        <<interface>>
        +resize(factor)
    }
    Shape <|-- Circle
    Shape <|-- Rectangle
    Shape <|-- Triangle
    Rectangle <|-- Square
    Resizable <|.. Circle
    Resizable <|.. Rectangle
```

- **Abstract class vs. interface:** every shape *is* a `Shape`, but only some *can* be resized. `Triangle` deliberately doesn't implement `Resizable`.
- `Shape implements Comparable<Shape>`, so a mixed list sorts by area with a plain `Collections.sort`.
- `Triangle` checks the **triangle inequality** and computes its area with **Heron's formula**.
- Uses Java 16+ pattern matching: `if (s instanceof Resizable r) r.resize(2);`

## 05 · Library Management

```mermaid
classDiagram
    class Library {
        -Map~String, Book~ books
        -Map~String, Member~ members
        -List~Loan~ loans
        +borrow(memberId, isbn, date) Loan
        +returnBook(isbn, date) double
        +search(text) List~Book~
        +overdue(today) List~Loan~
    }
    class Member {
        <<abstract>>
        +maxBooks()* int
        +loanDays()* int
    }
    Member <|-- Student
    Member <|-- Staff
    Library o-- Book
    Library o-- Member
    Library *-- Loan
    Loan --> Book
    Loan --> Member
    Book --> Genre
```

**Business rules (all covered by tests)**
| Rule | Student | Staff |
|---|---|---|
| Max books at once | 3 | 10 |
| Loan period | 14 days | 30 days |
| Late fine | 2 EGP / day | 2 EGP / day |
| Can borrow while holding an overdue book? | ❌ | ❌ |

- Dates use `java.time.LocalDate` and fines use `ChronoUnit.DAYS.between`
- Search and statistics use **Streams**: `filter`, `groupingBy`, `counting`

---

## 🚀 Run it yourself

**Requirements:** JDK 17+ (CI uses JDK 21)

```bash
git clone https://github.com/Alishadi26/java-oop.git
cd java-oop

# run every project's tests
./run-tests.sh

# run one project's demo
cd 03-bank-system
javac *.java && java Main
```

```
QuadraticEquation: 6 checks passed ✅
Account: 6 checks passed ✅
Bank system: 13 checks passed ✅
Shapes: 10 checks passed ✅
Library: 13 checks passed ✅
All projects passed.
```

---

## 💡 What I learned
- **Validate in the constructor.** An object that can't be created in an invalid state never needs checking later.
- **Put rules in one place.** `Library` enforces every borrowing rule, so `Book` and `Member` stay simple.
- **Prefer abstraction over `if (type == …)`.** Adding a new account type means adding a class, not editing `Bank`.
- **Testing changes how you design.** Writing `Tests.java` exposed the need for atomic transfers and read-only history.

---

<div align="center">

Made by **[Ali Shadi](https://github.com/Alishadi26)**, Computer Science @ AASTMT, Cairo

</div>
