# Interpolation Search in Java & HTML

## Overview

This project demonstrates the **Interpolation Search** algorithm using:

* **Java** – Console-based implementation.
* **HTML, CSS & JavaScript** – Interactive web-based implementation.

The web version allows users to enter a sorted array and a target element, then performs the search instantly in the browser.

---

## Features

* Interactive user interface
* Fast searching on sorted arrays
* Displays the index of the searched element
* Simple and beginner-friendly implementation
* No external libraries required

---

## Technologies Used

* Java
* HTML5
* CSS3
* JavaScript

---

## How Interpolation Search Works

Interpolation Search is an improved searching algorithm for **sorted arrays with uniformly distributed values**.

Instead of always checking the middle element (like Binary Search), it estimates the likely position of the target using the formula:

```text
pos = low + ((key - arr[low]) * (high - low))
      / (arr[high] - arr[low])
```

If the estimated position does not contain the target, the search range is reduced and the process repeats.

---

## Time Complexity

| Case         | Complexity   |
| ------------ | ------------ |
| Best Case    | O(1)         |
| Average Case | O(log log n) |
| Worst Case   | O(n)         |

---

## Space Complexity

```text
O(1)
```

---

## Sample Input

```text
Array:
10,20,30,40,50,60,70,80

Search Element:
60
```

## Sample Output

```text
Element found at index 5
```

---

## Project Structure

```text
Interpolation-Search/
│
├── InterpolationSearch.java
├── index.html
└── README.md
```

---

## Requirements

* The array must be **sorted in ascending order**.
* Interpolation Search performs best when the values are **uniformly distributed**.

---

## How to Run

### Java Version

1. Compile the program:

```bash
javac InterpolationSearch.java
```

2. Run the program:

```bash
java InterpolationSearch
```

---

### HTML Version

1. Open `index.html` in any modern web browser.
2. Enter the sorted array (comma-separated).
3. Enter the element to search.
4. Click **Search** to view the result instantly.

---

## Author

## &#x20;**Komugi** S
