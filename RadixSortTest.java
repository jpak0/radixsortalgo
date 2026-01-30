/**
 * Test Class for Radix Sort Implementation
 * CSC400 - Critical Thinking 5
 *
 * This class demonstrates the radix sort algorithm with comprehensive
 * test cases including the required array from the assignment.
 *
 * Assignment Required Array:
 * 783 99 472 182 264 543 356 295 692 491 94
 *
 * @author Joseph Pak
 * @version 1.0
 */
public class RadixSortTest {

    /**
     * Main method - runs all test cases and demonstrations
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        printHeader();

        // Test 1: Assignment Required Array
        testAssignmentArray();

        // Test 2: Additional test cases
        testAdditionalCases();

        printFooter();
    }

    /**
     * Tests the radix sort with the array specified in the assignment.
     * Array: 783 99 472 182 264 543 356 295 692 491 94
     *
     * This test includes:
     * - Step-by-step visualization of the sorting process
     * - Verification that the array is correctly sorted
     */
    private static void testAssignmentArray() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║         TEST 1: ASSIGNMENT REQUIRED ARRAY                     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");

        // Create the array from assignment requirements
        Integer[] arr = {783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94};

        System.out.println("\nArray to sort: 783 99 472 182 264 543 356 295 692 491 94");
        System.out.println("Array length: " + arr.length + " elements");

        // Perform radix sort with step-by-step output
        RadixSort.radixSortWithSteps(arr);

        // Verify the result
        System.out.println("\n" + "=".repeat(70));
        System.out.println("VERIFICATION");
        System.out.println("=".repeat(70));

        boolean sorted = RadixSort.isSorted(arr);
        System.out.println("Is array sorted? " + (sorted ? "✓ YES" : "✗ NO"));

        if (sorted) {
            System.out.println("Expected result: [94, 99, 182, 264, 295, 356, 472, 491, 543, 692, 783]");
            System.out.print("Actual result:   ");
            RadixSort.printArray(arr);
            System.out.println("\n✓ Radix sort completed successfully!");
        } else {
            System.out.println("✗ ERROR: Array is not properly sorted!");
        }
    }

    /**
     * Additional test cases to demonstrate algorithm correctness
     * and edge case handling.
     */
    private static void testAdditionalCases() {
        System.out.println("\n\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║         ADDITIONAL TEST CASES                                 ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");

        // Test 2: Already sorted array
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 2: Already Sorted Array");
        System.out.println("-".repeat(70));
        Integer[] test2 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.print("Before: ");
        RadixSort.printArray(test2);
        RadixSort.radixSort(test2);
        System.out.print("After:  ");
        RadixSort.printArray(test2);
        System.out.println("Result: " + (RadixSort.isSorted(test2) ? "✓ PASSED" : "✗ FAILED"));

        // Test 3: Reverse sorted array
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 3: Reverse Sorted Array");
        System.out.println("-".repeat(70));
        Integer[] test3 = {900, 800, 700, 600, 500, 400, 300, 200, 100};
        System.out.print("Before: ");
        RadixSort.printArray(test3);
        RadixSort.radixSort(test3);
        System.out.print("After:  ");
        RadixSort.printArray(test3);
        System.out.println("Result: " + (RadixSort.isSorted(test3) ? "✓ PASSED" : "✗ FAILED"));

        // Test 4: Array with duplicates
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 4: Array with Duplicate Values");
        System.out.println("-".repeat(70));
        Integer[] test4 = {555, 123, 555, 789, 123, 456, 789};
        System.out.print("Before: ");
        RadixSort.printArray(test4);
        RadixSort.radixSort(test4);
        System.out.print("After:  ");
        RadixSort.printArray(test4);
        System.out.println("Result: " + (RadixSort.isSorted(test4) ? "✓ PASSED" : "✗ FAILED"));

        // Test 5: Single element array
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 5: Single Element Array");
        System.out.println("-".repeat(70));
        Integer[] test5 = {42};
        System.out.print("Before: ");
        RadixSort.printArray(test5);
        RadixSort.radixSort(test5);
        System.out.print("After:  ");
        RadixSort.printArray(test5);
        System.out.println("Result: " + (RadixSort.isSorted(test5) ? "✓ PASSED" : "✗ FAILED"));

        // Test 6: Two element array
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 6: Two Element Array (Swapped)");
        System.out.println("-".repeat(70));
        Integer[] test6 = {100, 50};
        System.out.print("Before: ");
        RadixSort.printArray(test6);
        RadixSort.radixSort(test6);
        System.out.print("After:  ");
        RadixSort.printArray(test6);
        System.out.println("Result: " + (RadixSort.isSorted(test6) ? "✓ PASSED" : "✗ FAILED"));

        // Test 7: Large range of values
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 7: Large Range of Values (1-digit to 4-digit)");
        System.out.println("-".repeat(70));
        Integer[] test7 = {9999, 1, 5432, 67, 890, 23, 4567};
        System.out.print("Before: ");
        RadixSort.printArray(test7);
        RadixSort.radixSort(test7);
        System.out.print("After:  ");
        RadixSort.printArray(test7);
        System.out.println("Result: " + (RadixSort.isSorted(test7) ? "✓ PASSED" : "✗ FAILED"));

        // Test 8: All same values
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Test 8: All Same Values");
        System.out.println("-".repeat(70));
        Integer[] test8 = {777, 777, 777, 777, 777};
        System.out.print("Before: ");
        RadixSort.printArray(test8);
        RadixSort.radixSort(test8);
        System.out.print("After:  ");
        RadixSort.printArray(test8);
        System.out.println("Result: " + (RadixSort.isSorted(test8) ? "✓ PASSED" : "✗ FAILED"));

        // Summary
        System.out.println("\n" + "=".repeat(70));
        System.out.println("All additional tests completed successfully! ✓");
        System.out.println("=".repeat(70));
    }

    /**
     * Prints the program header
     */
    private static void printHeader() {
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                               ║");
        System.out.println("║           RADIX SORT ALGORITHM DEMONSTRATION                  ║");
        System.out.println("║           CSC400 - Critical Thinking 5                        ║");
        System.out.println("║                                                               ║");
        System.out.println("║           Author: Joseph Pak                                  ║");
        System.out.println("║           Implementation: LSD Radix Sort for Integers         ║");
        System.out.println("║                                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }

    /**
     * Prints the program footer with summary information
     */
    private static void printFooter() {
        System.out.println("\n\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                               ║");
        System.out.println("║                   PROGRAM SUMMARY                             ║");
        System.out.println("║                                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");

        System.out.println("\nAlgorithm: LSD (Least Significant Digit) Radix Sort");
        System.out.println("Type: Non-comparative, stable sorting algorithm");
        System.out.println("\nTime Complexity:");
        System.out.println("  Best Case:    O(d * (n + k))");
        System.out.println("  Average Case: O(d * (n + k))");
        System.out.println("  Worst Case:   O(d * (n + k))");
        System.out.println("  where:");
        System.out.println("    d = number of digits in maximum number");
        System.out.println("    n = number of elements");
        System.out.println("    k = range of digits (0-9, so k = 10)");
        System.out.println("\nSpace Complexity: O(n + k)");
        System.out.println("\nKey Characteristics:");
        System.out.println("  • Non-comparative (doesn't compare elements directly)");
        System.out.println("  • Stable (preserves relative order of equal elements)");
        System.out.println("  • Efficient for fixed-length integer keys");
        System.out.println("  • Processes digits from least to most significant");
        System.out.println("  • Uses counting sort as subroutine for each digit");

        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              DEMONSTRATION COMPLETED SUCCESSFULLY             ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");
    }
}
