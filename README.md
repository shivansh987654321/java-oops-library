# Java OOP Library

A small Java program that demonstrates the four core Object-Oriented Programming concepts using a simple library management example.

## Concepts covered

| Concept | Where it shows up |
| --- | --- |
| **Abstraction** | `LibraryItem` is an `abstract` class with an abstract `show()` method — it can't be instantiated directly. |
| **Encapsulation** | Fields like `id`, `title`, and `issued` are `private`, exposed only through getters and methods like `issue()` / `giveBack()`. |
| **Inheritance** | `Book` and `Magazine` both `extend LibraryItem`. |
| **Polymorphism** | Each subclass overrides `show()`, and the same `item.show()` call behaves differently based on the actual type. |

## Classes

- **`LibraryItem`** — abstract base class with `id`, `title`, and an `issued` flag.
- **`Book`** — adds an `author` field.
- **`Magazine`** — adds an `issueNo` field.
- **`Library`** — entry point with `main()`. Creates a mixed list of items, prints them, issues a couple, returns one, and prints again.

## Run it

```bash
javac Library.java
java Library
```

## Expected output

```
--- All Items ---
Book: 1 | Java Basics | Gosling | Available
Book: 2 | Clean Code | Martin | Available
Magazine: 3 | Tech Today | #42 | Available

--- After Issuing ---
Book: 1 | Java Basics | Gosling | Issued
Book: 2 | Clean Code | Martin | Available
Magazine: 3 | Tech Today | #42 | Issued

--- After Return ---
Book: 1 | Java Basics | Gosling | Available
Book: 2 | Clean Code | Martin | Available
Magazine: 3 | Tech Today | #42 | Issued
```
