import java.util.Arrays;

/**
 * WattWise Module 4: integrates seeded meter data, incident validation,
 * account search (Module 1), and consumption aggregation (Module 2).
 *
 * Compile from the repository root:
 *   javac DataGenerator.java Module1.java Module2.java Module3.java Module4.java
 * Run:
 *   java Module4
 *   java Module4 8 42
 */
public class Module4 {
    public static void main(String[] args) {
        int count = args.length > 0 ? Integer.parseInt(args[0]) : 8;
        long seed = args.length > 1 ? Long.parseLong(args[1]) : 42L;

        final DataGenerator.MeterRecord[] generated;
        try {
            generated = DataGenerator.generate(count, seed);
        } catch (IllegalArgumentException ex) {
            System.out.println("Input error: " + ex.getMessage());
            return;
        }

        int validCount = 0;
        for (DataGenerator.MeterRecord record : generated) {
            if (record.isValid()) validCount++;
        }
        if (validCount == 0) {
            System.out.println("No valid meter records available for billing operations.");
            return;
        }

        Module1.Bill[] bills = new Module1.Bill[validCount];
        int[] units = new int[validCount];
        int index = 0;
        for (DataGenerator.MeterRecord record : generated) {
            if (record.isValid()) {
                int accountId = Integer.parseInt(record.consumerId.substring(1));
                int consumed = record.getUnitsConsumed();
                bills[index] = new Module1.Bill(accountId, consumed);
                units[index] = consumed;
                index++;
            }
        }

        Arrays.sort(bills, (a, b) -> Integer.compare(a.accountId, b.accountId));
        int targetAccount = bills[validCount / 2].accountId;
        int[] linearComparisons = {0};
        int[] binaryComparisons = {0};
        int linearIndex = Module1.linearSearch(bills, targetAccount, linearComparisons);
        int binaryIndex = Module1.binarySearch(bills, targetAccount, binaryComparisons);

        Module2.recursiveCalls = 0;
        Module2.combineOperations = 0;
        long recursiveTotal = Module2.sumUnits(units, 0, units.length - 1);
        long iterativeTotal = Module2.iterativeSum(units);

        System.out.println("WattWise - Module 4: Integrated Billing Data Flow");
        System.out.println("Seed: " + seed + " | Generated records: " + count);
        System.out.println("Valid records: " + validCount + " | Invalid incidents: " + (count - validCount));
        System.out.println("Search target account: " + targetAccount);
        System.out.println("Linear search: " + (linearIndex >= 0 ? bills[linearIndex] : "not found")
                + " | comparisons=" + linearComparisons[0]);
        System.out.println("Binary search: " + (binaryIndex >= 0 ? bills[binaryIndex] : "not found")
                + " | comparisons=" + binaryComparisons[0]);
        System.out.println("Search results agree: " + (linearIndex == binaryIndex));
        System.out.println("Recursive consumption total: " + recursiveTotal + " units");
        System.out.println("Iterative total: " + iterativeTotal + " units");
        System.out.println("Aggregation results agree: " + (recursiveTotal == iterativeTotal));
        System.out.println("Recursive calls: " + Module2.recursiveCalls
                + " | Combine operations: " + Module2.combineOperations);
    }
}
