/**
 * Module 3 - Seeded Data Generator and Incident Validation
 * WattWise: Smart Electricity Billing
 *
 * Uses DataGenerator to create repeatable meter records, validates each
 * reading, and reports invalid-reading incidents.
 *
 * Compile and run from the repository root:
 *   javac DataGenerator.java Module3.java
 *   java Module3
 *   java Module3 8 42
 *
 * Arguments: <record-count> <seed>
 */
public class Module3 {

    public static void main(String[] args) {
        int count = args.length > 0 ? Integer.parseInt(args[0]) : 8;
        long seed = args.length > 1 ? Long.parseLong(args[1]) : 42L;

        if (count < 2) {
            System.out.println("Error: record count must be at least 2.");
            return;
        }

        DataGenerator.MeterRecord[] records;
        try {
            records = DataGenerator.generate(count, seed);
        } catch (IllegalArgumentException ex) {
            System.out.println("Unable to generate records: " + ex.getMessage());
            return;
        }

        int validCount = 0;
        int invalidCount = 0;

        System.out.println("WattWise - Module 3: Incident Validation");
        System.out.println("Seed: " + seed + " | Records: " + count);
        System.out.println("Consumer | Meter | Previous | Current | Units | Validation");

        for (DataGenerator.MeterRecord record : records) {
            System.out.println(record);
            if (record.isValid()) {
                validCount++;
            } else {
                invalidCount++;
                System.out.println("  -> Incident: meter reading is invalid for "
                        + record.consumerId);
            }
        }

        System.out.println("-----------------------------------------------");
        System.out.println("Valid records: " + validCount);
        System.out.println("Invalid incidents: " + invalidCount);
        System.out.println("Validation complete.");
        System.out.println("Run again with the same seed to reproduce the same data.");
    }
}
