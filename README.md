# Week 01 - Data Structures and Algorithms (Java 17)

VisionSpark DSA Internship, Week 01: 25 standalone exercises and a menu-driven Array Analytics Toolkit.

**Topics:** time and space complexity, arrays and strings, linear scan, two pointers, sliding window, prefix sum, Kadane's algorithm, matrix traversal.

## Folder structure

```
Week01-DSA/
  LinearScan/             5 programs
  TwoPointers/            5 programs
  SlidingWindow/          5 programs
  PrefixSum/              5 programs
  KadaneAndMatrix/        5 programs
  ArrayAnalyticsToolkit/  mini-project
  tests/                  test cases and runner
  README.md
```

## How to run (JDK 17 or newer)

Run these from the `Week01-DSA` folder:

```
java LinearScan/FindMinimum.java
java ArrayAnalyticsToolkit/ArrayAnalyticsToolkit.java
java tests/RunTests.java
```

The last command compiles and checks all 25 exercises (91 normal and boundary cases).

## Test status

91/91 cases passed, compiled with Java 17 source and target settings on OpenJDK 21. The toolkit was checked separately with a scripted menu session.

## Array Analytics Toolkit

Min/max, even/odd count, reverse, move zeros, second largest, prefix sums, range sum, maximum subarray, sliding-window sums, and matrix transpose, spiral and rotation.

| Operation | Time | Auxiliary space |
|---|---|---|
| Min/max, even/odd, second largest, max subarray | O(n) | O(1) |
| Reverse, move zeros, prefix sums, range sum | O(n) | O(n) |
| Window sums | O(n) | O(n - k + 1) |
| Matrix transpose, rotate, spiral | O(rows x cols) | O(rows x cols) |

## Complexity analysis

Auxiliary space excludes the input array or matrix.

### Linear Scan and Big-O

| # | Problem | File | Time | Auxiliary space | Algorithm |
|---|---|---|---|---|---|
| 01.1.1 | Find the Minimum | `FindMinimum.java` | O(n) | O(1) | Scan once and keep the smallest value seen. |
| 01.1.2 | Count Even Numbers | `CountEvenNumbers.java` | O(n) | O(1) | Scan once and count values divisible by 2. |
| 01.1.3 | Find the Second Distinct Largest | `SecondDistinctLargest.java` | O(n) | O(1) | Track the largest and second largest, skipping duplicates of the largest. |
| 01.1.4 | Check Whether an Array Is Nondecreasing | `CheckNondecreasing.java` | O(n) | O(1) | Compare each element with the one before it. Empty and single-element arrays count as sorted. |
| 01.1.5 | Count Occurrences of the Maximum | `CountMaximumOccurrences.java` | O(n) | O(1) | Keep the maximum and its frequency in a single pass. |

### Two Pointers

| # | Problem | File | Time | Auxiliary space | Algorithm |
|---|---|---|---|---|---|
| 01.2.1 | Reverse an Array In Place | `ReverseArray.java` | O(n) | O(1) | Swap the two ends and move both pointers inward. |
| 01.2.2 | Move Zeros to the End | `MoveZerosToEnd.java` | O(n) | O(1) | A read pointer finds non-zeros and a write pointer places them, keeping their order. |
| 01.2.3 | Remove Sorted Duplicates | `RemoveSortedDuplicates.java` | O(n) | O(1) for the removal (the printing copy uses O(n)) | Overwrite the front of the sorted array with each new value. |
| 01.2.4 | Test a Palindrome | `PalindromeCheck.java` | O(n) | O(1) beyond the input string | Compare characters from both ends, ignoring case, spaces and punctuation. |
| 01.2.5 | Find a Pair with a Specified Sum in a Sorted Array | `PairWithSum.java` | O(n) | O(1) | Move the left pointer up if the sum is too small, or the right pointer down if too large. |

### Sliding Window

| # | Problem | File | Time | Auxiliary space | Algorithm |
|---|---|---|---|---|---|
| 01.3.1 | Minimum Fixed-Window Sum | `MinimumWindowSum.java` | O(n) | O(1) | Slide a window of size k, updating its sum in constant time. |
| 01.3.2 | Count Windows with Sum Above a Threshold | `CountWindowsAboveThreshold.java` | O(n) | O(1) | Maintain the window sum and count windows strictly greater than the threshold. |
| 01.3.3 | Compute Moving Averages | `MovingAverages.java` | O(n) | O(1) | Keep a running window sum and divide it by k. |
| 01.3.4 | Longest Substring Without Repeats | `LongestUniqueSubstring.java` | O(n) average | O(min(n, c)), c = number of distinct characters | Remember each character's last index and move the window start past repeats. |
| 01.3.5 | Minimum Length Subarray At Least Target (Positive Values) | `MinLengthSubarray.java` | O(n) | O(1) | Grow the window, then shrink it while the sum is large enough. Prints 0 if impossible (or if the array is empty). |

### Prefix Sum

| # | Problem | File | Time | Auxiliary space | Algorithm |
|---|---|---|---|---|---|
| 01.4.1 | Range Sum Queries | `RangeSumQueries.java` | O(n + q) | O(n) | Precompute prefix sums so each inclusive range is one subtraction. |
| 01.4.2 | Find Equilibrium Index | `EquilibriumIndex.java` | O(n) | O(1) | Compare the left sum with total - left - current. Prints the first such index, or -1. |
| 01.4.3 | Running Totals | `RunningTotals.java` | O(n) | O(n) for the output array | Each position stores the sum of all elements up to it. |
| 01.4.4 | Count Subarrays with Sum K Using a Map | `SubarraySumK.java` | O(n) average | O(n) | A subarray sums to K when an earlier prefix equals current prefix - K. |
| 01.4.5 | Build a Two-Dimensional Prefix Sum | `PrefixSum2D.java` | O(rows x cols + q) | O(rows x cols) | Build 2D prefix sums, then answer rectangles with inclusion-exclusion. |

### Kadane and Matrix Traversal

| # | Problem | File | Time | Auxiliary space | Algorithm |
|---|---|---|---|---|---|
| 01.5.1 | Maximum Subarray | `MaximumSubarray.java` | O(n) | O(1) | Kadane's algorithm: keep the best sum ending at each position. |
| 01.5.2 | Maximum Circular Subarray | `MaximumCircularSubarray.java` | O(n) | O(1) | The answer is the normal Kadane maximum, or total minus the minimum subarray (the wrapping case). |
| 01.5.3 | Transpose a Matrix | `TransposeMatrix.java` | O(rows x cols) | O(rows x cols) for the result | Element (i, j) moves to (j, i). Works for rectangular matrices. |
| 01.5.4 | Spiral Traversal | `SpiralTraversal.java` | O(rows x cols) | O(1) beyond the output | Walk the outer boundary, then shrink the four edges inward. |
| 01.5.5 | Rotate a Square Matrix by 90 Degrees (Clockwise) | `RotateMatrix.java` | O(n^2) | O(1) | Transpose, then reverse each row. |

## Sample inputs and outputs

Input prompts are omitted from the output.

### 01.1.1 Find the Minimum

Input (n, then n integers):
```
5
7 2 9 -4 3
```
Output:
```
Minimum: -4
```

### 01.1.2 Count Even Numbers

Input (n, then n integers):
```
6
1 2 3 4 -6 0
```
Output:
```
Even count: 4
```

### 01.1.3 Find the Second Distinct Largest

Input (n, then n integers):
```
5
10 5 10 8 1
```
Output:
```
Second largest: 8
```

### 01.1.4 Check Whether an Array Is Nondecreasing

Input (n, then n integers):
```
5
1 2 2 3 9
```
Output:
```
Nondecreasing: true
```

### 01.1.5 Count Occurrences of the Maximum

Input (n, then n integers):
```
6
3 9 2 9 9 1
```
Output:
```
Maximum: 9, Count: 3
```

### 01.2.1 Reverse an Array In Place

Input (n, then n integers):
```
5
1 2 3 4 5
```
Output:
```
Reversed: [5, 4, 3, 2, 1]
```

### 01.2.2 Move Zeros to the End

Input (n, then n integers):
```
6
0 1 0 3 -2 0
```
Output:
```
Result: [1, 3, -2, 0, 0, 0]
```

### 01.2.3 Remove Sorted Duplicates

Input (n, then n integers (sorted)):
```
7
1 1 2 3 3 3 4
```
Output:
```
Unique count: 4
Unique values: [1, 2, 3, 4]
```

### 01.2.4 Test a Palindrome

Input (one line of text):
```
A man, a plan, a canal: Panama
```
Output:
```
Palindrome: true
```

### 01.2.5 Find a Pair with a Specified Sum in a Sorted Array

Input (n, then n integers (sorted), then target):
```
5
1 3 4 6 11
10
```
Output:
```
Pair: 4 6
```

### 01.3.1 Minimum Fixed-Window Sum

Input (n, then n integers, then k):
```
5
4 2 1 7 8
3
```
Output:
```
Minimum window sum: 7
```

### 01.3.2 Count Windows with Sum Above a Threshold

Input (n, then n integers, then k and threshold):
```
5
2 1 5 1 3
2 5
```
Output:
```
Windows above threshold: 2
```

### 01.3.3 Compute Moving Averages

Input (n, then n integers, then k):
```
4
1 3 2 6
2
```
Output:
```
Average: 2.00
Average: 2.50
Average: 4.00
```

### 01.3.4 Longest Substring Without Repeats

Input (one line of text (spaces count as characters)):
```
abcabcbb
```
Output:
```
Length: 3
Substring: abc
```

### 01.3.5 Minimum Length Subarray At Least Target (Positive Values)

Input (n, then n integers (positive), then target):
```
6
2 3 1 2 4 3
7
```
Output:
```
Minimum length: 2
```

### 01.4.1 Range Sum Queries

Input (n, then n integers, q, then q pairs l r):
```
5
2 4 -1 3 5
2
0 2
1 4
```
Output:
```
Sum: 5
Sum: 11
```

### 01.4.2 Find Equilibrium Index

Input (n, then n integers):
```
7
-7 1 5 2 -4 3 0
```
Output:
```
Equilibrium index: 3
```

### 01.4.3 Running Totals

Input (n, then n integers):
```
4
1 2 3 4
```
Output:
```
Running totals: [1, 3, 6, 10]
```

### 01.4.4 Count Subarrays with Sum K Using a Map

Input (n, then n integers, then K):
```
3
1 1 1
2
```
Output:
```
Subarray count: 2
```

### 01.4.5 Build a Two-Dimensional Prefix Sum

Input (rows cols, elements, q, then q lines r1 c1 r2 c2):
```
3 3
1 2 3
4 5 6
7 8 9
2
1 1 2 2
0 0 0 0
```
Output:
```
Prefix matrix:
[1, 3, 6]
[5, 12, 21]
[12, 27, 45]
Rectangle sum: 28
Rectangle sum: 1
```

### 01.5.1 Maximum Subarray

Input (n, then n integers):
```
9
-2 1 -3 4 -1 2 1 -5 4
```
Output:
```
Maximum subarray sum: 6
```

### 01.5.2 Maximum Circular Subarray

Input (n, then n integers):
```
3
5 -3 5
```
Output:
```
Maximum circular sum: 10
```

### 01.5.3 Transpose a Matrix

Input (rows cols, then elements):
```
2 3
1 2 3
4 5 6
```
Output:
```
[1, 4]
[2, 5]
[3, 6]
```

### 01.5.4 Spiral Traversal

Input (rows cols, then elements):
```
3 3
1 2 3
4 5 6
7 8 9
```
Output:
```
Spiral: 1 2 3 6 9 8 7 4 5
```

### 01.5.5 Rotate a Square Matrix by 90 Degrees (Clockwise)

Input (rows cols (equal), then elements):
```
3 3
1 2 3
4 5 6
7 8 9
```
Output:
```
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
```

## Assumptions

- Array elements and matrix values fit in `int`; sums use `long`.
- Indices are 0-based and ranges are inclusive.
- Programs expect numeric input where numbers are asked for.
- The palindrome check ignores case, spaces and punctuation.
