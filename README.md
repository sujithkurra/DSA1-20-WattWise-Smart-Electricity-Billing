# WattWise: Smart Electricity Billing

Team number:20;
Sujith Kurra - 2620080098 - sujithkurra,
B.V.S Tejesh - 2620080086 - bandaruvenkatasaitejesh,
Vishwatejamettu - 2620030038 - vishwatejamettu7-hash.

## Abstract

WattWise: Smart Electricity Billing is intended for electricity consumers and billing staff. It aims to answer questions such as electricity consumed during a billing period, estimated charges under the applicable tariff, and comparisons of usage or charges across periods. Replace this with your faculty-approved abstract and final scope.

## How to run

Run these commands from the repository root.

```bash
# Generate 8 sample meter records using fixed seed 42
javac DataGenerator.java
java DataGenerator 8 42

# Module 1 (CO1): linear search and binary search
javac Module1.java
java Module1

# Module 2 (CO2): recursive consumption aggregation
javac Module2.java
java Module2
```

The data generator accepts two optional arguments: record count and seed. Reusing the same seed reproduces the same sample records, including the injected invalid-reading incident.

## Progress

| Week | Target | Status | Done by |
|------|--------|--------|---------|
| 1 | M1 - CO1: linear and binary search | Done | |
| 2 | M2 - CO2: recursive aggregation | Done | |
| 3 | M3 - seeded data generator and incident validation | In progress | |
| 4 | M4 - integrate modules and data flow | Not started | |
| 5 | M5 - testing and operation-count verification | Not started | |
| 6 | M6 - final review and demo rehearsal | Not started | |
