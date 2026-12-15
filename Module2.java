/**
 * WattWise Module 2 (CO2): recursive divide-and-conquer bill-unit aggregation.
 * Compile/run from repository root:
 *   javac modules/Module2.java
 *   java -cp modules Module2
 */
public class Module2 {
    static long recursiveCalls = 0;
    static long combineOperations = 0;

    // Base case: one bill record. Recursive case: split range and combine sums.
    static long sumUnits(int[] units, int left, int right) {
        recursiveCalls++;
        if (left == right) return units[left];

        int mid = left + (right - left) / 2;
        long leftSum = sumUnits(units, left, mid);
        long rightSum = sumUnits(units, mid + 1, right);
        combineOperations++;
        return leftSum + rightSum;
    }

    static long iterativeSum(int[] units) {
        long sum = 0;
        for (int value : units) sum += value;
        return sum;
    }

    public static void main(String[] args) {
        // Fixed sample data keeps the classroom demo reproducible.
        int[] monthlyUnits = {184, 236, 198, 812, 190, 221, 175, 264};

        long recursiveTotal = sumUnits(monthlyUnits, 0, monthlyUnits.length - 1);
        long iterativeTotal = iterativeSum(monthlyUnits);

        System.out.println("WattWise CO2 - Recursive Consumption Summary");
        System.out.println("Records: " + monthlyUnits.length);
        System.out.println("Total consumed units: " + recursiveTotal);
        System.out.println("Iterative total matches: " + (recursiveTotal == iterativeTotal));
        System.out.println("Recursive calls: " + recursiveCalls);
        System.out.println("Combine operations: " + combineOperations);
        System.out.println("Time complexity: O(n) | Auxiliary call-stack space: O(log n)");
    }
}