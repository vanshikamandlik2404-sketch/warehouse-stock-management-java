# Task 02 Overview: Stock Movements

## What we have (inputs)
- practice-data.csv: 24 stock movements (fictional practice data)
- data-dictionary.csv: meaning of the 5 fields
- Task 01 classes: Item, Direction, Movement

## What we created
- MovementService.java: applies in/out movements and keeps stock per SKU per warehouse
- Main.java: reads the CSV, applies every movement, writes reports, runs 3 tests

## What it is used for
Keeping stock numbers correct. The one rule: stock never goes below zero.

## Why it is needed
Without the rule, one wrong "out" slip would show negative stock (for example -9 pens). Every later report would then be wrong, and orders could be promised that cannot be fulfilled.

## Results
17 movements applied, 7 rejected for insufficient stock.

## Limitations
- Stock lives in memory only and is not saved between runs.
- Opening stock is assumed to be 0.
- No partial shipments: an "out" larger than stock is rejected completely.
- Not safe for several users or threads at once.
- Simple CSV reader: no commas inside quoted values.
- Movements are applied in file order, so a different order can give different results.

## Possible improvements
- Load opening stock from a file.
- Save balances to a database.
- Add automated JUnit tests.
- Add a reorder warning when stock is low.
