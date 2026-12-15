# WattWise: Smart Electricity Billing

**Team number:** 20

## Team members

| Name | Roll number | GitHub username |
|---|---|---|
| Sujith Kurra | 2620080098 | [@sujithkurra](https://github.com/sujithkurra) |
| B.V.S. Tejesh | 2620080086 | [@bandaruvenkatasaitejesh](https://github.com/bandaruvenkatasaitejesh) |
| Vishwatejamettu | 2620030038 | [@vishwatejamettu7-hash](https://github.com/vishwatejamettu7-hash) |

## Abstract

WattWise: Smart Electricity Billing is intended for electricity consumers and billing staff. It aims to answer questions such as electricity consumed during a billing period, estimated charges under the applicable tariff, and comparisons of usage or charges across periods. Replace this with your faculty-approved abstract and final scope.

## Project files

- `DataGenerator.java` — reproducible seeded meter-record generator with one injected invalid-reading incident.
- `Module1.java` — CO1 comparison of linear search and binary search for billing records.
- `Module2.java` — CO2 recursive divide-and-conquer aggregation of consumed units, compared with an iterative sum.

## Requirements

- Java JDK (with `javac` and `java`)
- Git

## How to run

Run these commands from the repository root:

```bash
# Generate 8 sample meter records using fixed seed 42
javac DataGenerator.java
java DataGenerator 8 42

# CO1: linear search vs binary search
javac Module1.java
java Module1

# CO2: recursive consumption aggregation
javac Module2.java
java Module2
```

The data generator accepts optional arguments: `<record-count> <seed>`. Use the same seed to reproduce the same valid records and injected incident. The final generated row is intentionally invalid (current reading is below previous reading) to demonstrate validation.

## Algorithm summary

| Module | Approach | Time complexity | Space note |
|---|---|---|---|
| CO1 | Linear search | O(n) | O(1) |
| CO1 | Binary search (sorted account IDs) | O(log n) | O(1) |
| CO2 | Recursive divide-and-conquer sum | O(n) | O(log n) call stack |
| CO2 | Iterative sum baseline | O(n) | O(1) |

## Progress and next steps

Update milestone status with the team's confirmed schedule and work evidence. The current repository contains the CO1 and CO2 demo implementations and the seeded data generator. Remaining work should reflect the final course requirements, testing, integration, documentation, and presentation rehearsal.
