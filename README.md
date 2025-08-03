# prefix‑sum‑questions‑practice 🧮

**Java solutions for prefix‑sum / range‑sum query problems.**  
A growing repository of algorithmic practice in Java, featuring space‑ and time‑efficient solutions built on prefix‑sum techniques.

## 🔍 Overview

This repo is dedicated to **Java implementations of prefix‑sum (cumulative sum) array problems**, such as range‑sum queries. It includes:
- Concise **problem summaries** (written in your own words).
- Clear **link to the original problem** (e.g. LeetCode #370).
- Fully commented `.java` files with edge‑case handling.
- Instructions on how to compile and execute solutions locally.

Why fork it? This project can help you:
- Learn how to structure code for algorithm practice.
- Build credibility with recruiters by showcasing well‑documented solutions.
- Keep your GitHub activity green and organized.


---

## 🧩 Problems

### Problem 1: Range Sum Query II (Prefix-Sum Variation)

**Summary:**  
Given an integer array `A` (length *N*) and a list of index‑ranges `B`, compute the sum of each subarray `A[L]…A[R]` (0-based inclusive). For instance:

```text
A = [1, 2, 3, 4, 5], queries = [[0,3], [1,2]] → [10, 5]
A = [2, 2, 2], queries = [[0,0], [1,2]]           → [2, 4]
