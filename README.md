# SOFT3215 HW3 — Library Management System

## Project overview

This group project for SOFT3215 Software Architecture implements a command-line library management system in Java. A librarian can maintain a catalog, register members, and track which books are on loan. The application models one lendable copy per ISBN and allows each member to borrow up to five books at a time.

The main goal of the homework is to demonstrate the layered architectural style. The application is organized into four Java packages, each responsible for a different part of a library operation. For example, the menu collects the details of a borrowing request, the business layer decides whether the loan is allowed, the data access layer records the loan, and the storage layer holds the record in memory.

## What the application does

- **Add a book.** Enter an ISBN, title, and author to create a catalog entry. The application checks that all three fields have values and rejects an ISBN that already exists.
- **Remove a book.** Enter its ISBN to remove it from the catalog. If the book is on loan, the application asks for it to be returned first.
- **Search the catalog.** Look up a book by its exact ISBN or search by part of a title or author’s name. Title and author searches ignore capitalization and display every matching book.
- **Register a member.** Create a library membership with a unique member ID and a full name. The member uses that ID when borrowing or returning books.
- **Borrow a book.** Enter a registered member’s ID and the book’s ISBN. The loan succeeds when the book is available and the member currently holds fewer than five books.
- **Return a book.** Enter the borrower’s member ID and the ISBN. The system checks that the loan belongs to that member before recording the return. The book then becomes available to borrow again.
- **List current loans.** Display all books currently on loan, including each book’s ISBN, title, author, and the borrower’s ID and name.

## How the four layers work

| Layer | Package and class | Responsibility |
|---|---|---|
| Presentation | `presentation.Main` | Displays the menu, reads keyboard input, calls the requested business operation, and prints results or error messages. |
| Business logic | `business.LibraryService` | Enforces rules such as the five-book limit, book availability, and borrower ownership. It coordinates operations through the repository and returns results to the menu. |
| Data access | `dataaccess.LibraryRepository` | Provides operations for finding books and members, saving loans, and retrieving current loans. It translates those requests into operations on the storage tables. |
| Data storage | `storage.MemoryTable` | Holds records in private in-memory maps. It provides operations to retrieve, save, remove, and list records. |

The dependencies run in one direction: `presentation` → `business` → `dataaccess` → `storage`. The menu can ask the service to borrow a book without knowing how loans are stored. Likewise, the storage class can save a record without knowing the borrowing rules.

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

