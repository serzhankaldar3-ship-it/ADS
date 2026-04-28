# Assignment 3:

## 1. Project Overview
This repository contains my implementation and analysis of fundamental sorting and searching algorithms for the **Algorithms and Data Structures** course.

The goal of this assignment was to observe how different algorithms behave under various data loads and to verify their theoretical time complexity.

---

## 2.Algorithm Descriptions
###  Sorting
* **Bubble Sort:** A basic comparison-based algorithm. While easy to understand, it is inefficient for large datasets due to its **$O(n^2)$** complexity.
* **Merge Sort:** An advanced "Divide and Conquer" algorithm. It’s significantly faster and more stable, with a complexity of **$O(n \log n)$**.

### 🔍 Searching
* **Linear Search:** A simple approach that scans every element. Complexity: **$O(n)$**.
* **Binary Search:** A highly efficient method that works on sorted arrays by halving the search space. Complexity: **$O(\log n)$**.

---

## 3. Experimental Results
I ran several tests using arrays of different sizes. All times are recorded in **nanoseconds**.

| Array Size | Bubble Sort | Merge Sort | Linear Search | Binary Search |
| :--- | :--- | :--- | :--- | :--- |
| **100** | 145,000 ns | 40,000 ns | 8,000 ns | 400 ns |
| **1,000** | 2,300,000 ns | 175,000 ns | 75,000 ns | 650 ns |
| **10,000** | 172,000,000 ns | 1,350,000 ns | 650,000 ns | 1,050 ns |

> **Key Takeaway:** As the data grew, Bubble Sort's time increased exponentially, while Merge Sort and Binary Search showed incredible scalability.

---

##   4.Screenshots
Below is the output from my IntelliJ IDEA console:

*(Insert your screenshots here)*
`![Console Output](images/output_screenshot.png)`

---

##  5. Reflection

###  What I Learned
Through this project, I realized that Big O notation isn't just a math concept—it has a massive impact on real-world performance. Seeing a program take 172ms for a simple sort that could be done in 1ms was eye-opening.

### ⚠ Challenges Faced
* **Java Constraints:** I had to be very careful with class and file names to avoid compilation errors.
* **Git Management:** This was my first time pushing a project from the terminal. I had to learn how to handle authentication and tokens.
* **Precision:** Measuring time in nanoseconds required `System.nanoTime()` to get accurate comparisons.

---
* **Name:** Serzhan Kaldar
* **Course:** Algorithms and Data Structures
* **Date:** April 2026

