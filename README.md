# WattWise: Smart Electricity Billing

Team number:20;
Sujith Kurra - 2620080098 - sujithkurra,
B.V.S Tejesh - 2620080086 - bandaruvenkatasaitejesh,
Mettu Vishwa Teja - 2620030038 - vishwatejamettu7-hash.

## Abstract

WattWise: Smart Electricity Billing is intended for electricity consumers and billing staff. It aims to answer questions such as electricity consumed during a billing period, estimated charges under the applicable tariff, and comparisons of usage or charges across periods. Replace this with your faculty-approved abstract and final scope.

## How to run

Run these commands from the repository root.

```bash
# Module 1 (CO1): linear search and binary search
javac Module1.java
java Module1

# Module 2 (CO2): recursive consumption aggregation
javac Module2.java
java Module2

# Module 3 (M3): seeded data generator and incident validation
javac DataGenerator.java Module3.java
java Module3

# Run Module 3 with 8 records and fixed seed 42 (reproducible output)
java Module3 8 42
```

Module 3 accepts two optional arguments: record count and seed. The default values are 8 and 42. Reusing the same seed reproduces the same sample records, including the injected invalid-reading incident. The final generated record is intentionally invalid so the validation logic can report it.

## Progress

| Week | Target | Status | Done by |
|------|--------|--------|---------|
| 1 | M1 - CO1: linear and binary search | Done | Sujith Kurra |
| 2 | M2 - CO2: recursive aggregation | Done | Sujith Kurra |
| 3 | M3 - seeded data generator and incident validation | Done | B.V.S Tejesh |
| 4 | M4 - integrate modules and data flow | Done | B.V.S Tejesh |
| 5 | M5 - testing and operation-count verification | Not started | |
| 6 | M6 - final review and demo rehearsal | Not started | |
