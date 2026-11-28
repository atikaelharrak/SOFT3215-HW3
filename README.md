# SOFT3215 HW3 — Library Management System

A Java command-line application for managing books, members, and loans. It uses four architectural layers and stores data in memory. Each run starts with an empty library.

## Compile and run in GitHub Codespaces

The project requires Java 17 or newer. Open the Codespaces terminal. From the repository root, go to the project folder:

```bash
cd SOFT3215_Role2/LibraryHW3
```

If you are already in the folder containing this README and `src`, start with the following commands:

```bash
javac -d out -sourcepath src src/presentation/Main.java
java -cp out presentation.Main
```

The first command compiles all four packages into `out`. The second starts the application. When `Choice>` appears, enter a menu number and follow the prompts. Enter `0` at the main menu to exit.

## Menu

| Choice | Operation |
|---|---|
| 1 | Add a book by entering its ISBN, title, and author. |
| 2 | Remove a book by ISBN. A borrowed book must be returned first. |
| 3 | Search by title, author, or ISBN. Title and author searches accept partial, case-insensitive matches. ISBN searches use an exact match. |
| 4 | Register a member with a unique member ID and full name. |
| 5 | Borrow an available book using a member ID and ISBN. Each member may borrow up to five books at a time. |
| 6 | Return a book using the original borrower's member ID and the ISBN. |
| 7 | List all currently borrowed books and their borrowers. |
| 0 | Exit the application. |

Each ISBN represents one lendable copy. Returning a book makes it available again and frees one borrowing slot for the member.

## Example borrowing session

Start the application and paste the lines below at `Choice>`. They add *North Pier*, register Ada Kaya, borrow the book for her, and display the current loans.

```text
1
9780000000019
North Pier
Mina Vale
4
M01
Ada Kaya
5
M01
9780000000019
7
```

The loan list should include:

```text
9780000000019 | North Pier | Mina Vale | M01 | Ada Kaya
```

## Project structure

| Java package | Main class | Responsibility |
|---|---|---|
| `presentation` | `Main` | Reads menu input, calls the business layer, and displays results. |
| `business` | `LibraryService` | Validates requests and enforces rules such as book availability and the five-book limit. |
| `dataaccess` | `LibraryRepository` | Provides operations for reading and updating books, members, and loans. |
| `storage` | `MemoryTable` | Stores records in private in-memory maps and provides operations to read, write, and remove them. |

Dependencies follow this order: `presentation` → `business` → `dataaccess` → `storage`.

## References and assistance

- SOFT3215 Software Architecture, Fall 2026, Homework 3 assignment brief.
- OpenAI ChatGPT assisted with drafting the Java implementation, README, and verification scenario.
