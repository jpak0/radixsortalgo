# Radix Sort Algorithm Implementation
## CSC400 - Critical Thinking 5

### Author
Joseph Pak

---

## Overview

This project implements the **LSD (Least Significant Digit) Radix Sort** algorithm in Java for sorting Integer objects. Radix sort is a non-comparative sorting algorithm that processes integers digit by digit, achieving O(d × (n + k)) time complexity.

---

## Assignment Array

**Required Array**: `783 99 472 182 264 543 356 295 692 491 94`

**Sorted Result**: `94 99 182 264 295 356 472 491 543 692 783`

---

## Files Included

| File | Description |
|------|-------------|
| `RadixSort.java` | Main radix sort algorithm implementation |
| `RadixSortTest.java` | Comprehensive test class with 8+ test cases |
| `StepByStepAnalysis.txt` | Detailed walkthrough of sorting process |
| `BigOhAnalysis.txt` | Complete Big-Oh complexity analysis |
| `CSC400_CT5_Submission.txt` | Comprehensive submission document |
| `README.md` | This file - project documentation |
| `.gitignore` | Git ignore configuration |

---

## How to Compile and Run

### Compile
```bash
javac RadixSort.java RadixSortTest.java
```

### Run
```bash
java RadixSortTest
```

---

## Program Output Overview

The program demonstrates:

1. **Assignment Array Sorting** - Step-by-step visualization of sorting the required array
2. **Multiple Test Cases** - 8 comprehensive test cases covering:
   - Already sorted arrays
   - Reverse sorted arrays
   - Arrays with duplicates
   - Edge cases (single element, two elements)
   - Large ranges (1-digit to 4-digit numbers)
   - All same values
3. **Algorithm Summary** - Time/space complexity and key characteristics

---

## Algorithm Details

### What is Radix Sort?

Radix sort is a **non-comparative sorting algorithm** that sorts integers by processing individual digits. It works from the **least significant digit (LSD)** to the **most significant digit (MSD)**, using counting sort as a stable subroutine for each digit position.

### How It Works

**Given Array**: `[783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94]`

**Pass 1 - Sort by ones digit**:
```
783→3, 99→9, 472→2, 182→2, 264→4, 543→3, 356→6, 295→5, 692→2, 491→1, 94→4
Result: [491, 472, 182, 692, 783, 543, 264, 94, 295, 356, 99]
```

**Pass 2 - Sort by tens digit**:
```
491→9, 472→7, 182→8, 692→9, 783→8, 543→4, 264→6, 94→9, 295→9, 356→5, 99→9
Result: [543, 356, 264, 472, 182, 783, 491, 692, 94, 295, 99]
```

**Pass 3 - Sort by hundreds digit**:
```
543→5, 356→3, 264→2, 472→4, 182→1, 783→7, 491→4, 692→6, 94→0, 295→2, 99→0
Result: [94, 99, 182, 264, 295, 356, 472, 491, 543, 692, 783] ✓
```

---

## Complexity Analysis

### Time Complexity

**Formula**: `O(d × (n + k))`

Where:
- **d** = number of digits in maximum number
- **n** = number of elements
- **k** = range of digits (0-9, so k = 10)

For our array:
- n = 11 elements
- d = 3 digits (max = 783)
- k = 10 (decimal digits)

**Time**: `O(3 × (11 + 10)) = O(63)` ≈ `O(n)`

### Space Complexity

**Auxiliary Space**: `O(n + k)`

- Output array: O(n)
- Count array: O(k) = O(10)
- Loop variables: O(1)

### All Cases

- **Best Case**: O(d × (n + k))
- **Average Case**: O(d × (n + k))
- **Worst Case**: O(d × (n + k))

All cases have the same complexity because radix sort always processes all digit positions regardless of input distribution.

---

## Key Features

### Algorithm Characteristics

✓ **Non-comparative** - Never compares two elements directly
✓ **Stable** - Preserves relative order of equal elements
✓ **Efficient** - Faster than O(n log n) sorts for small d
✓ **Predictable** - Same complexity for all input distributions
✓ **Simple** - Easy to understand and implement

### Implementation Features

✓ **Well-documented code** - Comprehensive comments throughout
✓ **Step-by-step visualization** - See each sorting pass
✓ **Multiple test cases** - 8+ test scenarios
✓ **Error handling** - Handles edge cases gracefully
✓ **Verification** - Automatic correctness checking

---

## When to Use Radix Sort

### Best Use Cases

- **Integer sorting** with small digit count
- **Fixed-length strings**
- **Need for stability** in sorting
- **Large n** with small d (many elements, few digits)

### When to Avoid

- **Floating-point numbers**
- **Large digit counts** (d >> log n)
- **Variable-length strings**
- **Memory constraints** (needs O(n) extra space)

---

## Comparison with Other Sorts

| Algorithm | Time (Average) | Space | Stable | Comparative |
|-----------|---------------|-------|--------|-------------|
| Radix Sort | O(d(n+k)) | O(n+k) | Yes | No |
| Quick Sort | O(n log n) | O(log n) | No | Yes |
| Merge Sort | O(n log n) | O(n) | Yes | Yes |
| Heap Sort | O(n log n) | O(1) | No | Yes |
| Counting Sort | O(n+k) | O(k) | Yes | No |

**Performance for our array (n=11, d=3)**:
- Radix Sort: O(63) operations
- Merge/Quick Sort: O(38) operations
- Bubble Sort: O(121) operations

**Performance for larger arrays (n=1000, d=3)**:
- Radix Sort: O(3000) operations ✓ **Best**
- Merge/Quick Sort: O(10,000) operations
- Bubble Sort: O(1,000,000) operations

Radix sort becomes **3× faster** for large n!

---

## Test Results

All 8 test cases **PASSED** ✓

1. ✓ Assignment array (11 elements)
2. ✓ Already sorted array
3. ✓ Reverse sorted array
4. ✓ Array with duplicates
5. ✓ Single element array
6. ✓ Two element array
7. ✓ Large range (1-4 digits)
8. ✓ All same values

**Success Rate**: 100%

---

## Sample Output

```
╔═══════════════════════════════════════════════════════════════╗
║           RADIX SORT ALGORITHM DEMONSTRATION                  ║
║           CSC400 - Critical Thinking 5                        ║
╚═══════════════════════════════════════════════════════════════╝

Array to sort: 783 99 472 182 264 543 356 295 692 491 94
Array length: 11 elements

======================================================================
RADIX SORT - STEP-BY-STEP EXECUTION
======================================================================

Original array: [783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94]

Maximum value: 783
Number of digits: 3
Number of passes required: 3

----------------------------------------------------------------------
Pass 1: Sorting by ones (1's place) digit
----------------------------------------------------------------------
After pass 1: [491, 472, 182, 692, 783, 543, 264, 94, 295, 356, 99]

----------------------------------------------------------------------
Pass 2: Sorting by tens (10's place) digit
----------------------------------------------------------------------
After pass 2: [543, 356, 264, 472, 182, 783, 491, 692, 94, 295, 99]

----------------------------------------------------------------------
Pass 3: Sorting by hundreds (100's place) digit
----------------------------------------------------------------------
After pass 3: [94, 99, 182, 264, 295, 356, 472, 491, 543, 692, 783]

======================================================================
Final sorted array: [94, 99, 182, 264, 295, 356, 472, 491, 543, 692, 783]
======================================================================

Is array sorted? ✓ YES
```

---

## Documentation Files

### StepByStepAnalysis.txt
Detailed walkthrough of the sorting process including:
- Initial array analysis
- Complete breakdown of each pass
- Counting sort subroutine details
- Element-by-element tracking
- Verification steps

### BigOhAnalysis.txt
Comprehensive complexity analysis including:
- Line-by-line time analysis
- Mathematical proof of O(d × (n + k))
- Best/average/worst case analysis
- Space complexity breakdown
- Comparison with other algorithms
- When to use radix sort

### CSC400_CT5_Submission.txt
Complete submission document with:
- Assignment requirements checklist
- Program overview and features
- Source code documentation
- Execution output
- Testing and verification
- File listing

---

## Code Structure

### RadixSort.java

```java
public class RadixSort {
    // Main algorithm
    public static void radixSort(Integer[] arr)

    // Helper methods
    private static int getMax(Integer[] arr)
    private static void countingSortByDigit(Integer[] arr, int exp)

    // Utilities
    public static void radixSortWithSteps(Integer[] arr)
    public static void printArray(Integer[] arr, String message)
    public static boolean isSorted(Integer[] arr)
}
```

### RadixSortTest.java

```java
public class RadixSortTest {
    public static void main(String[] args)

    private static void testAssignmentArray()
    private static void testAdditionalCases()
    private static void printHeader()
    private static void printFooter()
}
```

---

## GitHub Repository

**URL**: https://github.com/jpak0/radixsortalgo.git

Contains all source code, documentation, and test cases.

---

## Learning Outcomes

This project demonstrates understanding of:

- **Non-comparative sorting algorithms**
- **Digit-based processing techniques**
- **Stable sorting and its importance**
- **Counting sort as a subroutine**
- **Big-Oh complexity analysis**
- **Time-space tradeoffs**
- **Algorithm selection criteria**
- **Comprehensive testing practices**

---

## Key Takeaways

1. **Radix sort is efficient** when d (digits) is small and n (elements) is large
2. **Stability is crucial** for correctness when processing multiple digits
3. **Non-comparative sorts** can outperform O(n log n) comparison-based sorts
4. **Understanding the problem domain** helps choose the right algorithm
5. **Proper testing** ensures algorithm correctness across various inputs

---

## Contact

Joseph Pak
CSC400 - Data Structures and Algorithms
Critical Thinking Assignment 5
