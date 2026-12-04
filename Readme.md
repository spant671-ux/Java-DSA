# ☕ Java-DSA

Welcome to my Java & DSA learning repository! This repo documents my journey mastering Java from the ground up, covering core fundamentals through hands-on code examples, structured study notes, and practical problem-solving.

---

## 📚 Table of Contents
- [📖 Study Notes & Handbook](#-study-notes--handbook)
- [📂 Topics Directory](#-topics-directory)
- [🚀 Getting Started](#-getting-started)
- [🛠️ Tech Stack & Tools](#️-tech-stack--tools)
- [📝 Progress Tracker](#-progress-tracker)

---

## 📖 Study Notes & Handbook

All conceptual explanations, syntax references, key rules, and quick-reference tables are documented in:
👉 **[NOTES.md](./NOTES.md)**

### Topics Covered:
1. **Hello World & Java Basics** – Class structure, `main` method, `System.out.println()`, and how Java compiles & runs.
2. **Variables** – Declaration, assignment, initialization, naming rules & conventions (`camelCase`, `UPPER_SNAKE_CASE`).
3. **Data Types** – All 8 primitive types (`byte` → `double`, `boolean`, `char`), sizes, ranges, and char arithmetic.
4. **Operators** – Arithmetic, assignment, relational, logical, unary (prefix vs. postfix), and bitwise operators.
5. **Taking Input** – `Scanner` class, reading all data types, `BigInteger`, and the `nextLine()` gotcha.
6. **Conditionals** – `if`, `if-else`, `if-else-if` ladder, nested conditions, `switch`, and ternary operator.
7. **Loops** – `for` loop, step increments, nested loops, `for-each`, `break` & `continue`.
8. **Pattern Printing** – 9 patterns using nested loops: solid/hollow rectangles, triangles, pyramids, parallelogram.
9. **Arrays** – 1D & 2D arrays, jagged arrays, traversal, user input, and common problems (sum, product, min, max).
10. **Strings** – `String` object basics, concatenation, `.length()` vs `.length`, `.charAt()`, immutability.
11. **Methods / Functions** – `void` & return-type methods, parameters, overloading, call by value, variable scoping.
12. **Basic Maths for DSA** – Digits extraction, count, sum, reversal, palindrome, prime $O(\sqrt{N})$, GCD (Euclidean), LCM, Armstrong, and Perfect numbers.

---

## 📂 Topics Directory

| # | Folder | Files | Description | Key Learnings |
|---|---|---|---|---|
| 01 | [`src/first_program`](./src/first_program) | `main.java` | Classic Hello World — entry point | Class structure, `public static void main`, `println` |
| 02 | [`src/variables`](./src/variables) | `variables.java` | Variable rules & naming | Declaration vs. assignment vs. initialization, `camelCase` |
| 03 | [`src/datatypes`](./src/datatypes) | `dataTypes.java` | All 8 primitive data types | `int`, `float`, `double`, `char`, `boolean`, char arithmetic |
| 04 | [`src/operators`](./src/operators) | 6 files | Complete operator coverage | Arithmetic, assignment, relational, logical, unary, bitwise |
| 05 | [`src/taking_input`](./src/taking_input) | `userInput.java` | Reading user input | `Scanner`, `nextInt()`, `nextBigInteger()`, `nextBoolean()` |
| 06 | [`src/conditionals`](./src/conditionals) | 6 files | All conditional constructs | `if`, `if-else`, `if-else-if`, nested, `switch`, ternary |
| 07 | [`src/loops`](./src/loops) | 6 files | Loop constructs | `for`, nested loops, step increments, `break`, `continue` |
| 08 | [`src/pattern_printing`](./src/pattern_printing) | 12 files | Pattern programs using nested loops | Rectangles, triangles, pyramids, hollow patterns |
| 09 | [`src/array_basics`](./src/array_basics) | 4 files | 1D & 2D array fundamentals | Declaration, input, traversal, jagged arrays, min/max/sum |
| 10 | [`src/string_basics`](./src/string_basics) | `string.java` | String basics | Concatenation, `.length()`, `.charAt()`, immutability |
| 11 | [`src/methods`](./src/methods) | 7 files | Methods & functions | `void`, return types, overloading, call by value, scoping |
| 12 | [`src/basic_maths`](./src/basic_maths) | 11 files | Fundamental Math for DSA | Digit extraction, count, sum, reversal, palindrome, prime $O(\sqrt{N})$, GCD, LCM, Armstrong, Perfect numbers |
| 13 | [`src/oops`](./src/oops) | 2 packages | Object-Oriented Programming | Classes, objects, fields, methods, constructors |

---

## 🚀 Getting Started

Make sure you have **Java JDK** installed. Compile files into the `out` folder and run from there:

```bash
# Compile & run any file
javac -d out src/package_name/FileName.java
java -cp out package_name.FileName
```

### Quick Examples:
```bash
# Hello World
javac -d out src/first_program/main.java
java -cp out first_program.main

# Operators
javac -d out src/operators/arithmeticOperators.java
java -cp out operators.arithmeticOperators

# Arrays
javac -d out src/array_basics/takingInput.java
java -cp out array_basics.takingInput

# Methods
javac -d out src/methods/practice.java
java -cp out methods.practice
```

---

## 🛠️ Tech Stack & Tools
- **Language:** [Java](https://www.java.com/) (JDK 17+)
- **IDE:** [IntelliJ IDEA](https://www.jetbrains.com/idea/) / VS Code
- **Build:** `javac` (command-line compilation)
- **Version Control:** Git & GitHub

---

## 📝 Progress Tracker

- [x] Hello World
- [x] Variables
- [x] Data Types
- [x] Operators (Arithmetic, Assignment, Relational, Logical, Unary, Bitwise)
- [x] Taking Input (Scanner)
- [x] Conditionals (if, if-else, if-else-if, nested if-else, switch, ternary)
- [x] Loops (for, nested loops, break, continue)
- [x] Pattern Printing (9 patterns — solid, hollow, triangles, pyramids)
- [x] Arrays (1D, 2D, jagged arrays, input, traversal, sum, product, min, max)
- [x] Strings (concatenation, length, charAt)
- [x] Methods / Functions (void, parameters, return types, overloading, call by value, scoping)
- [x] Basic Maths for DSA (digit extraction, count, sum, reversal, palindrome, prime, GCD, LCM, Armstrong, perfect numbers)
- [ ] Object-Oriented Programming (Classes, Objects, Inheritance, Polymorphism)

---

## 🤝 Contributing

This is a personal learning repository. Feel free to fork it and use it for your own Java & DSA journey!

---

*Happy Coding & Learning! 🚀*
