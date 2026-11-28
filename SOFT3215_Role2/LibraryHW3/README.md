# SOFT3215 HW3 · Library Management System

## Run in a browser

Use a multi-file Java workspace with a terminal and JDK 17 or newer. The four package directories must stay together. For example, sign in to GitHub Codespaces, open a blank template and upload the project ZIP into the browser editor's Explorer. Open Terminal → New Terminal in the directory containing the ZIP and run:

```sh
unzip SOFT3215_Role2.zip
cd LibraryHW3
javac -version
javac -d out -sourcepath src src/presentation/Main.java
java -cp out presentation.Main
```

If your browser compiler accepts project folders, upload the extracted LibraryHW3 folder, use src as the source root, and set the main class to presentation.Main. In a terminal already inside LibraryHW3, start with the javac commands above. No external libraries are required.

## Try one loan

Type one answer per prompt. For a compiler with a standard-input box, paste the following lines in order before pressing Run.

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
0
```

The loan list should show: 9780000000019 | North Pier | Mina Vale | M01 | Ada Kaya

## Menu and data

1 adds a book, 2 removes it, 3 searches, 4 registers a member, 5 borrows, 6 returns, 7 lists all current loans and 0 exits. Choose a unique member ID during registration. This implementation models one lendable copy per ISBN. Title and author searches accept case-insensitive fragments. ISBN and member ID lookups use exact matches. A member can hold five books at once. Only the borrower can return a book, and a book must be returned before removal. Every new run starts empty.

## Source layout

| Package | Main class | Responsibility |
|---|---|---|
| presentation | Main | Reads input, calls the service and prints results. |
| business | LibraryService | Validates operations, enforces loan rules and supplies result records to the menu. |
| dataaccess | LibraryRepository | Provides operations on book, member and loan records. |
| storage | MemoryTable | Stores keyed values in private in-memory maps and returns immutable list snapshots. |

## References and assistance

Project requirements: SOFT3215 Software Architecture, Fall 2026, HW #3. OpenAI ChatGPT assisted with drafting the Java implementation, README and verification scenario. Include this acknowledgement in the group's final references.

Browser workspace reference: https://docs.github.com/en/codespaces/developing-in-a-codespace/creating-a-codespace-from-a-template
