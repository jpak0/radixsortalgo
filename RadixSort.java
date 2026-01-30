/**
 * Radix Sort Implementation for Integer Objects
 * CSC400 - Critical Thinking 5
 *
 * Radix sort is a non-comparative sorting algorithm that sorts integers
 * by processing individual digits. It sorts from the least significant
 * digit (LSD) to the most significant digit (MSD) using counting sort
 * as a stable subroutine.
 *
 * Key Features:
 * - Non-comparative sorting algorithm
 * - Stable sort (preserves relative order of equal elements)
 * - Processes digits from right to left (LSD radix sort)
 * - Uses counting sort for each digit position
 *
 * @author Joseph Pak
 * @version 1.0
 */
public class RadixSort {

    /**
     * Main radix sort algorithm for Integer array.
     * Sorts the array in ascending order by processing each digit position.
     *
     * Algorithm Steps:
     * 1. Find the maximum number to determine number of digits
     * 2. For each digit position (from least to most significant):
     *    - Use counting sort to sort by current digit
     * 3. Array is sorted after processing all digit positions
     *
     * @param arr the array of integers to be sorted
     *
     * Time Complexity: O(d * (n + k))
     *   where d = number of digits in max number
     *         n = number of elements
     *         k = range of digit values (0-9, so k=10)
     *
     * Space Complexity: O(n + k)
     *   - Output array: O(n)
     *   - Count array: O(k) = O(10) = O(1)
     */
    public static void radixSort(Integer[] arr) {
        // Handle edge cases
        if (arr == null || arr.length <= 1) {
            return;
        }

        // Step 1: Find the maximum number to determine number of digits
        int max = getMax(arr);

        // Step 2: Perform counting sort for each digit position
        // exp represents the current digit position (1, 10, 100, etc.)
        // Continue until we've processed all digits of the maximum number
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }
    }

    /**
     * Finds the maximum value in the array.
     * Used to determine how many digit positions need to be processed.
     *
     * @param arr the array of integers
     * @return the maximum value in the array
     *
     * Time Complexity: O(n) - must scan all elements
     * Space Complexity: O(1) - only uses one variable
     */
    private static int getMax(Integer[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    /**
     * Performs counting sort on the array based on a specific digit position.
     * This is a stable sort, meaning equal elements maintain their relative order.
     *
     * The digit at position 'exp' is extracted using: (arr[i] / exp) % 10
     * For example, to get the ones digit: (783 / 1) % 10 = 3
     *              to get the tens digit: (783 / 10) % 10 = 8
     *              to get the hundreds digit: (783 / 100) % 10 = 7
     *
     * @param arr the array to sort
     * @param exp the current digit position (1 for ones, 10 for tens, etc.)
     *
     * Time Complexity: O(n + k) where k=10 (digits 0-9)
     * Space Complexity: O(n + k)
     */
    private static void countingSortByDigit(Integer[] arr, int exp) {
        int n = arr.length;
        Integer[] output = new Integer[n];  // Output array to store sorted values
        int[] count = new int[10];          // Count array for digits 0-9

        // Step 1: Initialize count array to 0
        for (int i = 0; i < 10; i++) {
            count[i] = 0;
        }

        // Step 2: Store count of occurrences of each digit
        // Extract the digit at position 'exp' for each number
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        // Step 3: Change count[i] to contain actual position of this digit in output
        // This makes the sort stable (preserves relative order)
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Step 4: Build the output array
        // Process from right to left to maintain stability
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Step 5: Copy the output array back to arr
        // arr now contains numbers sorted by current digit
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    /**
     * Utility method to print an array.
     * Used for debugging and displaying intermediate steps.
     *
     * @param arr the array to print
     * @param message optional message to display before the array
     */
    public static void printArray(Integer[] arr, String message) {
        if (message != null && !message.isEmpty()) {
            System.out.print(message);
        }
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    /**
     * Utility method to print an array with a specific format.
     * Displays each element with consistent spacing.
     *
     * @param arr the array to print
     */
    public static void printArray(Integer[] arr) {
        printArray(arr, "");
    }

    /**
     * Verifies if an array is sorted in ascending order.
     * Used for testing and validation.
     *
     * @param arr the array to check
     * @return true if array is sorted, false otherwise
     */
    public static boolean isSorted(Integer[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Enhanced radix sort with step-by-step visualization.
     * This version prints the array state after each digit pass
     * to demonstrate how the algorithm works.
     *
     * @param arr the array of integers to be sorted
     */
    public static void radixSortWithSteps(Integer[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("RADIX SORT - STEP-BY-STEP EXECUTION");
        System.out.println("=".repeat(70));

        System.out.print("\nOriginal array: ");
        printArray(arr);

        int max = getMax(arr);
        System.out.println("\nMaximum value: " + max);

        // Count number of digits in max
        int numDigits = 0;
        int temp = max;
        while (temp > 0) {
            numDigits++;
            temp /= 10;
        }
        System.out.println("Number of digits: " + numDigits);
        System.out.println("Number of passes required: " + numDigits);

        int passNumber = 1;
        for (int exp = 1; max / exp > 0; exp *= 10) {
            System.out.println("\n" + "-".repeat(70));
            String digitName = "";
            if (exp == 1) digitName = "ones (1's place)";
            else if (exp == 10) digitName = "tens (10's place)";
            else if (exp == 100) digitName = "hundreds (100's place)";
            else digitName = exp + "'s place";

            System.out.println("Pass " + passNumber + ": Sorting by " + digitName + " digit");
            System.out.println("-".repeat(70));

            countingSortByDigit(arr, exp);

            System.out.print("After pass " + passNumber + ": ");
            printArray(arr);
            passNumber++;
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.print("Final sorted array: ");
        printArray(arr);
        System.out.println("=".repeat(70));
    }
}
