# warehouse-stock-management-java
# Task 02: Implement Stock Movements

**Java Developer Internship - SWYNEX Technologies**
**Author:** Vanshika Mandlik

## About this task

This is part of a simulated warehouse management project. In this task I wrote a program that applies stock movements to a warehouse: `in` adds stock and `out` removes stock. The most important rule is that **stock can never go below zero**.

All data used here is fictional practice data.

## What the program does

1. Reads 24 stock movements from `data/practice-data.csv`.
2. Checks every movement.
3. Updates the stock if the movement is valid.
4. Rejects the movement, with a reason, if it is not valid.
5. Saves a log of what happened and the final stock.
6. Runs three tests.

## Files

| File | What it does |
|------|--------------|
| `src/Item.java` | A stock item. Its SKU cannot be changed. |
| `src/Direction.java` | Allows only two values: `IN` and `OUT`. |
| `src/Movement.java` | One stock movement. It checks itself when created. |
| `src/MovementService.java` | The main logic. It applies movements and keeps the stock. |
| `src/Main.java` | Reads the file, saves the reports and runs the tests. |
| `data/practice-data.csv` | The input: 24 practice movements. |
| `output/movement-log.csv` | Shows APPLIED or REJECTED for each movement. |
| `output/balances.csv` | The final stock for each item in each warehouse. |
| `output/test-run.txt` | The output of the test run. |
| `output/validation-results.csv` | Expected result and observed result for each test. |
| `docs/overview.md` | A short overview with the limitations. |

## How to run

You need Java (JDK 8 or later). Open a terminal inside the `task02` folder and run:

```
javac -d out src/*.java
java -cp out Main
```

## Expected output

```
T01 Normal input: applied=17 rejected=7
T02 Missing quantity: REJECTED - quantity is missing
T03 Over-withdrawal: REJECTED - insufficient stock: available 10, requested 999 | balance before=10 after=10
```

## Design decisions

- **Private final fields and no setters.** Once a movement or item is created, it cannot be changed.
- **Stock is stored by SKU and warehouse.** Stock in WH-A cannot be shipped from WH-B.
- **Check before changing.** The program checks the stock first and only then subtracts, so a rejected movement never changes anything.
- **Two kinds of errors.**
  - `IllegalArgumentException`: the movement itself is wrong (for example a missing or negative quantity).
  - `IllegalStateException`: the movement is fine, but cannot be done now (for example a duplicate ID or not enough stock).
- **No partial shipments.** If an `out` is larger than the stock, the whole movement is rejected.

## Assumptions

- Every item starts with 0 stock, because no opening stock was given.
- Movements are applied in the order they appear in the file.
- Quantity is a whole number of pieces.
- Missing values are rejected and never replaced.
- Each `movement_id` can be used only once.

## Results

17 movements were applied and 7 were rejected because there was not enough stock (`MOVEMENT-0002`, `0005`, `0008`, `0010`, `0013`, `0018` and `0020`).

| Test | Case | Result |
|------|------|--------|
| T01 | Normal input | PASS |
| T02 | Missing quantity | PASS |
| T03 | Taking 999 when stock is 10 | PASS |

## Limitations

- Stock is kept in memory and is not saved after the program ends.
- Opening stock is assumed to be 0.
- The program is not designed for several users at the same time.
- The CSV reader is simple and does not support commas inside quoted values.
- The order of the movements decides which ones are rejected.

## Possible improvements

- Load opening stock from a file.
- Save the stock in a database.
- Add automated JUnit tests.
- Add a warning when stock is low.

## What I learned

- How immutable classes work and why setters are not always needed.
- The difference between `IllegalArgumentException` and `IllegalStateException`.
- How to use a `Map` and a `Set` in Java.
- How to validate input and test a rule with expected and observed results.
