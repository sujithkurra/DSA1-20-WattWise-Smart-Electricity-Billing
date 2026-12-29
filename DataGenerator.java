import java.util.Random;

/**
 * WattWise shared seeded meter-data generator used by Module 3 and Module 4.
 */
public class DataGenerator {
    public static final class MeterRecord {
        final String consumerId;
        final String meterId;
        final int previousReading;
        final int currentReading;

        MeterRecord(String consumerId, String meterId, int previousReading, int currentReading) {
            this.consumerId = consumerId;
            this.meterId = meterId;
            this.previousReading = previousReading;
            this.currentReading = currentReading;
        }

        int getUnitsConsumed() { return currentReading - previousReading; }

        boolean isValid() {
            return previousReading >= 0 && currentReading >= previousReading;
        }

        @Override
        public String toString() {
            return consumerId + " | " + meterId + " | " + previousReading + " | "
                    + currentReading + " | " + getUnitsConsumed() + " | "
                    + (isValid() ? "VALID" : "INVALID");
        }
    }

    /** Generates count records from seed; the final record is an intentional invalid incident. */
    public static MeterRecord[] generate(int count, long seed) {
        if (count < 2) throw new IllegalArgumentException("record count must be at least 2");
        Random random = new Random(seed);
        MeterRecord[] records = new MeterRecord[count];

        for (int i = 0; i < count - 1; i++) {
            int previous = 700 + random.nextInt(1800);
            int units = 90 + random.nextInt(260);
            records[i] = new MeterRecord(
                    String.format("C%04d", 1001 + i),
                    String.format("M-%03d", 201 + i), previous, previous + units);
        }

        int previous = 1500 + random.nextInt(500);
        records[count - 1] = new MeterRecord(
                String.format("C%04d", 1000 + count),
                String.format("M-%03d", 200 + count), previous, previous - 25);
        return records;
    }
}
