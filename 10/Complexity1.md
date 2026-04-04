# Complexity Assignment

## Exercise 1: Table of Computing Times

The following table shows the calculated computing times assuming one operation takes 1 nanosecond (10^(-9) seconds).

| k | n (10^k) | ld(n) | n | n * ld(n) | n^2 | n^3 | 2^n |
|---|---|---|---|---|---|---|---|
| 1 | 10 | 3 ns | 10 ns | 33 ns | 100 ns | 1 us | 1 us |
| 2 | 100 | 7 ns | 100 ns | 664 ns | 10 us | 1 ms | 4 * 10^13 years |
| 3 | 1,000 | 10 ns | 1 us | 10 us | 1 ms | 1 s | infinity |
| 4 | 10,000 | 13 ns | 10 us | 133 us | 100 ms | 17 min | infinity |
| 5 | 100,000 | 17 ns | 100 us | 2 ms | 10 s | 12 days | infinity |
| 6 | 1,000,000 | 20 ns | 1 ms | 20 ms | 17 min | 31,688 years | infinity |
| 7 | 10,000,000 | 23 ns | 10 ms | 233 ms | 1 day | > 10^7 years | infinity |
| 8 | 100,000,000 | 27 ns | 100 ms | 3 s | 116 days | > 10^10 years | infinity |
| 9 | 1,000,000,000 | 30 ns | 1 s | 30 s | 32 years | > 10^13 years | infinity |
| 10| 10,000,000,000 | 33 ns | 10 s | 5 min | 3,168 years | > 10^16 years | infinity |


## Exercise 2: Complexity Classes (Average Case)

Assignment of algorithms to their complexity classes based on the lecture material:

 O(log n):
    * Binary search
    * Calculation of the checksum of a decimal number
    * Fast exponentiation

 O(n):
    * Linear search
    * Fibonacci numbers (Iterative calculation)

 O(n log n):
    * Merge Sort
    * Quicksort

 O(n^2):
    * Insertion Sort
    * Selection Sort
    * Bubble Sort

 O(2^n) (Exponential):
    * Fibonacci numbers (Naive recursive calculation)

---

## Exercise 3: Code Analysis

(a) for (int i = 0; i < n; ++i);
* Complexity: O(n)
* Explanation: Simple loop iterating from 0 to n, executing the body n times.

(b) for (int i = 100; i < n; ++i);
* Complexity: O(n)
* Explanation: The loop runs n - 100 times. Since constants are ignored in Big-O notation, it remains O(n).

(c) for (int i = 1; i <= n; i=i+i);
* Complexity: O(log n)
* Explanation: The loop variable 'i' doubles each iteration (1, 2, 4, 8...). The number of steps is logarithmic base 2.

(d) for (int i = 1; i <= n; ++i) for (int j = n; j > i; --j);
* Complexity: O(n^2)
* Explanation: This is a dependent nested loop. The inner loop runs n-1, n-2, ..., 1 times. The sum of these iterations is n(n-1)/2, which is quadratic.

(e) for (int i = n/2; i < n; ++i);
* Complexity: O(n)
* Explanation: The loop runs from n/2 to n, which is n/2 iterations. Constants are ignored, so O(n).

(f) for (int i = 0; i < n ; ++i) for (int j = 1; j <= n*n; ++j);
* Complexity: O(n^3)
* Explanation: The outer loop runs n times. The independent inner loop runs n*n times for *each* outer iteration. Total operations = n * n^2 = n^3.