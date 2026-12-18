# Task 02: Implement stock movements (simulated warehouse project)

## What it does
`MovementService` applies `in` and `out` movements and never allows a negative balance.
`Item`, `Movement` and `Direction` are reused from Task 01.

## How to run (JDK 8 or later, from this folder)
    javac -d out src/*.java
    java -cp out Main

## Workflow
`data/practice-data.csv` (original, unchanged) -> `MovementService` -> `output/movement-log.csv` and `output/balances.csv`

## Fields
movement_id and sku (text identifiers), direction (in/out), quantity (whole pieces), warehouse (text code).

## Assumptions
- Every balance starts at 0, because no opening stock is supplied.
- Balances are kept separately for each SKU in each warehouse.
- Movements are applied in file order.
- An outbound movement larger than the balance is rejected completely; processing continues.
- Missing values are rejected, never replaced.
- A movement_id can be applied only once.

## Results
17 movements applied, 7 rejected (0002, 0005, 0008, 0010, 0013, 0018, 0020) because stock was insufficient.

## Validation
See `output/validation-results.csv`. T02 and T03 use synthetic rows (IDs starting with TEST-).

## Limitations
- Balances are kept in memory and are not saved between runs, apart from the output report.
- Not designed for multiple threads.
- The simple CSV reader does not support commas inside quoted values.
