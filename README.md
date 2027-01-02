# DSA in Java

Data Structures & Algorithms practice in Java — clean solutions with the approach and time/space complexity explained for every problem. Useful for BCA/BTech placement preparation.

By **Rishab Kumar** — final-year BCA student, CIMAGE Professional College, Patna.

## Features
- 18 placement-level problems solved in plain Java (no external libraries)
- Approach and complexity explained below for every problem
- Test cases in `Main.java` verify every solution

## Tech stack
- Java (collections: HashMap, Arrays, sorting; linked lists; bit manipulation; dynamic programming)

## Problems and approach

| # | Problem | Approach | Time | Space |
|---|---|---|---|---|
| 1 | Two Sum | Store seen values in a HashMap; for each number check if `target - num` was already seen | O(n) | O(n) |
| 2 | Maximum Subarray (Kadane) | Track best subarray ending at current index; restart when it goes negative | O(n) | O(1) |
| 3 | Binary Search | Halve the search range on a sorted array until found or empty | O(log n) | O(1) |
| 4 | Valid Palindrome | Two pointers from both ends, skipping non-alphanumeric characters, case-insensitive | O(n) | O(1) |
| 5 | Merge Intervals | Sort by start time, then merge overlapping intervals in one pass | O(n log n) | O(n) |
| 6 | Move Zeroes | Two pointers: copy non-zero values forward, fill the rest with zeroes | O(n) | O(1) |
| 7 | Valid Parentheses | Push opening brackets on a stack; every closing bracket must match the top | O(n) | O(n) |
| 8 | Best Time to Buy and Sell Stock | Track the minimum price so far and the best profit from selling today | O(n) | O(1) |
| 9 | Longest Substring Without Repeating Characters | Sliding window with a HashMap of last seen index for each character | O(n) | O(n) |
| 10 | Reverse Linked List | Walk the list once, flipping each node's `next` pointer to the previous node | O(n) | O(1) |
| 11 | Linked List Cycle | Floyd's tortoise and hare: slow moves one step, fast moves two; if they meet, a cycle exists | O(n) | O(1) |
| 12 | Majority Element | Boyer-Moore voting: keep a candidate and a counter; increment on match, decrement otherwise, reset candidate when the counter hits zero | O(n) | O(1) |
| 13 | Single Number | XOR every number: pairs cancel out (`a ^ a = 0`, `a ^ 0 = a`), leaving the one unpaired value | O(n) | O(1) |
| 14 | Climbing Stairs | Dynamic programming: ways to reach step `n` = ways to reach `n-1` + ways to reach `n-2`; keep only the last two values | O(n) | O(1) |
| 15 | First Unique Character | Count letter frequencies in one pass, then return the first index whose count is exactly 1 | O(n) | O(1) |
| 16 | Contains Duplicate | Add each value to a HashSet; if a value is already present, a duplicate exists | O(n) | O(n) |
| 17 | Valid Anagram | Count character frequencies of the first string in a HashMap, then decrement while scanning the second; any missing or exhausted character means not an anagram | O(n) | O(n) |
| 18 | Product of Array Except Self | Two passes without division: first store the product of everything to the left of each index, then multiply by the running product of everything to the right | O(n) | O(1) extra |

## How to run
```bash
cd src
javac Main.java Solutions.java
java -ea Main
```

## Project structure
```
src/
  Solutions.java   All problem solutions
  Main.java        Test cases that verify the solutions
```

## Future scope
- Recursion & backtracking
- Trees (traversals, height, BST search)
- Dynamic programming basics

## Author

**Rishab Kumar** — final-year BCA student, CIMAGE Professional College, Patna (2024–2027). Open to internships and entry-level IT roles.

- GitHub: https://github.com/ezrishab
- LinkedIn: https://www.linkedin.com/in/ezrishab/

## Connect with Rishab Kumar

**Rishab Kumar (@ezrishab)** — Final-Year BCA Student at CIMAGE Professional College, Patna, India (2024–2027) · Flutter, Java, React, Python, DSA & DBMS · Open to Internships

- 🌐 Website: https://ezrishab.github.io/
- 💻 GitHub: https://github.com/ezrishab
- 💼 LinkedIn: https://www.linkedin.com/in/ezrishab/
- 📸 Instagram: https://www.instagram.com/ezrishab/
- 🔵 Google Developer: https://g.dev/ezrishab
