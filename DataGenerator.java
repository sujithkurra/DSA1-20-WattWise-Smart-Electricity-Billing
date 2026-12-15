import java.util.Random;

/**
 * WattWise seeded electricity-billing data generator.
 *
 * Compile and run from the repository root:
 *   javac DataGenerator.java
 *   java DataGenerator
 *   java DataGenerator 8 42
 *
 * Arguments: <record-count> <seed>
 * The final row is a deliberately injected invalid-reading incident
 * (current reading is lower than previous reading) for validation demos.
 */
public class DataGenerator {
    static class MeterRecord {
        final String consumerId;
        final String meterId;
        final int previousReading;
        final int currentReading;

        MeterRecord(String consumerId, String meterId,
                    int previousReading, int currentReading) {
            this.consumerId = consumerId;
            this.meterId = meterId;
            this.previousReading = previousReading;
            this.currentReading = currentReading;
        }

        int unitsUsed() {
            return currentReading - previousReading;
        }

        boolean isValid() {
            return previousReading >= 0 && currentReading >= previousReading;
        }

        @Override
        public String toString() {
            return consumerId + " | " + meterId + " | " + previousReading
                    + " | " + currentReading + " | " + unitsUsed()
                    + " | " + (isValid() ? "VALID" : "INVALID INCIDENT");
        }
    }

    static MeterRecord[] generate(int count, long seed) {
        if (count < 2) {
            throw new IllegalArgumentException("Record count must be at least 2.");
        }

        Random random = new Random(seed);
        MeterRecord[] records = new MeterRecord[count];

        // Generate reproducible valid consumer meter records.
        for (int i = 0; i < count - 1; i++) {
            int previous = 700 + random.nextInt(1800);
            int units = 90 + random.nextInt(260);
            int current = previous + units;

            records[i] = new MeterRecord(
                    String.format("C%04d", 1001 + i),
                    String.format("M-%03d", 201 + i),
                    previous,
                    current
            );
        }

        // Inject one deterministic invalid reading for incident handling.
        int incidentPrevious = 1500 + random.nextInt(500);
        records[count - 1] = new MeterRecord(
                String.format("C%04d", 1001 + count - 1),
                String.format("M-%03d", 201 + count - 1),
                incidentPrevious,
                incidentPrevious - 25
        );

        return records;
    }

    public static void main(String[] args) {
        int count = args.length > 0 ? Integer.parseInt(args[0]) : 8;
        long seed = args.length > 1 ? Long.parseLong(args[1]) : 42L;

        MeterRecord[] records = generate(count, seed);

        System.out.println("WattWise - Seeded Electricity Meter Data");
        System.out.println("Seed: " + seed + " | Records: " + count);
        System.out.println("Consumer | Meter | Previous | Current | Units | Validation");

        int validCount = 0;
        int invalidCount = 0;
        for (MeterRecord record : records) {
            System.out.println(record);
            if (record.isValid()) validCount++;
            else invalidCount++;
        }

        System.out.println("Valid records: " + validCount);
        System.out.println("Injected incidents: " + invalidCount);
        System.out.println("Re-run with the same seed to reproduce identical records.");
    }
}
