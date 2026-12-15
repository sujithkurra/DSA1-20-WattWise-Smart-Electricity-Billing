import java.util.Arrays;

/**
 * WattWise Module 1 (CO1): compare brute-force linear search with binary search.
 * Compile/run from repository root:
 *   javac modules/Module1.java
 *   java -cp modules Module1
 */
public class Module1 {
    static class Bill {
        final int accountId;
        final int units;
        Bill(int accountId, int units) {
            this.accountId = accountId;
            this.units = units;
        }
        @Override public String toString() {
            return "Account " + accountId + " | " + units + " units";
        }
    }

    static int linearSearch(Bill[] bills, int target, int[] comparisons) {
        for (int i = 0; i < bills.length; i++) {
            comparisons[0]++;
            if (bills[i].accountId == target) return i;
        }
        return -1;
    }

    // Requires bills to be sorted by accountId.
    static int binarySearch(Bill[] bills, int target, int[] comparisons) {
        int low = 0, high = bills.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons[0]++;
            if (bills[mid].accountId == target) return mid;
            if (bills[mid].accountId < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Bill[] bills = {
            new Bill(1001, 184), new Bill(1002, 236),
            new Bill(1003, 198), new Bill(1004, 812),
            new Bill(1005, 190), new Bill(1006, 221),
            new Bill(1007, 175), new Bill(1008, 264)
        };
        Arrays.sort(bills, (a, b) -> Integer.compare(a.accountId, b.accountId));
        int target = 1006;
        int[] linearCount = {0}, binaryCount = {0};
        int li = linearSearch(bills, target, linearCount);
        int bi = binarySearch(bills, target, binaryCount);

        System.out.println("WattWise CO1 - Billing Record Search");
        System.out.println("Target account: " + target);
        System.out.println("Linear search: " + (li < 0 ? "not found" : bills[li])
                + " | comparisons=" + linearCount[0] + " | O(n)");
        System.out.println("Binary search: " + (bi < 0 ? "not found" : bills[bi])
                + " | comparisons=" + binaryCount[0] + " | O(log n)");
        System.out.println("Both approaches return the same record: " + (li == bi));
    }
}