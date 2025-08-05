# 🧮 Prefix Sum: Even-Indexed Range Sum Queries

This repository contains a Java implementation for solving range sum queries over an array — specifically targeting the sum of elements at even indices within given ranges. The solution uses an optimized prefix sum approach for efficient performance on large inputs.

---

## 🚀 Problem Statement

You are given:

- An integer array A of size N
- A 2D array B of size Q, where each query B[i] = [L, R] specifies a range

For each query, calculate the sum of elements in A that are located at even indices within the range [L, R] (0-based indexing).

---

## 🧾 Input Format

- Integer array A of size N
- 2D array B of size Q × 2, where each row contains a pair [L, R]

---

## ✅ Constraints

- 1 ≤ N ≤ 100,000  
- -100,000 ≤ A[i] ≤ 100,000  
- 1 ≤ Q ≤ 100,000  
- 0 ≤ L ≤ R < N  

---

## 🛠️ Implementation Details

The approach uses a modified prefix sum array that stores cumulative sums only for even indices. This allows each query to be answered in O(1) time after an initial O(N) preprocessing step.

### Key Highlights:

- The prefix sum array skips odd indices by carrying forward the previous even sum.
- For any query [L, R], if L = 0 → result = prefixSum[R]  
  Else → result = prefixSum[R] - prefixSum[L-1]

---

## 🧪 Example

### Input
A = [2, 8, 3, 9, 15]  
B = [[1, 4], [0, 2], [2, 3]]

### Output
[18, 5, 3]

---

## 📄 File Overview

- Solution.java → Java code containing the prefix sum logic
- README.md → Problem explanation and usage

---

# Time Complexity 

Preprocessing (prefix sum array): O(N)

Answering each query: O(1)

Total for Q queries: O(Q)

# Total Time Complexity:
O(N + Q)

# Space Complexity
Prefix sum array: O(N)

Result array for queries: O(Q)

# Total Space Complexity:
O(N + Q)

## 👩‍💻 Author

Shivangi Yadav
