# Lab 5: Stacks and Queues Using Arrays and Objects

**Course:** CpE 211 — Data Structures and Algorithms  
**Institution:** Cor Jesu College — College of Engineering  
**Instructor:** Engr. Jamie Eduardo Rosal, MSCPE  

---

## 1. Project Overview

This Java laboratory project implements array-based **Stack** (`LIFO`) and **Circular Queue** (`FIFO`) data structures from scratch without relying on built-in collection classes. Both structures enforce capacity bounds, handle overflow and underflow states cleanly, and support real-world scenarios such as a note-taking **Undo** mechanism and a **Help Desk** customer service queue.

---

## 2. Project Files

* **`ArrayStack.java`** — Array-backed LIFO stack implementation supporting `push(int x)`, `pop()`, `peek()`, `isEmpty()`, `isFull()`, and `display()`.
* **`ArrayQueue.java`** — Circular array-backed FIFO queue implementation supporting `enqueue(int x)`, `dequeue()`, `peek()`, `isEmpty()`, `isFull()`, and `display()`.
* **`Main.java`** *(or driver/simulation class)* — Demonstrates practical stack (Undo history) and queue (customer arrival service) workflows.
* **`LabTestRunner.java`** — Automated verification harness validating empty underflow, inspection (`peek`/`display`), capacity overflow, circular wrap-around, and complete LIFO/FIFO drain ordering using Java assertions (`-ea`).
* **`run-test.java`** — A batch file that runs the automated test for this project

---

## 3. Data Structure Summary

### `ArrayStack` (LIFO — Last-In, First-Out)
* **How it works:** Elements are added and removed from a single end tracked by the `top` index (initialized to `-1` when empty).
* **Core Operations:**
  * `push(int x)`: Checks `isFull()` (`top == capacity - 1`), increments `top`, and stores `x` in $O(1)$ time.
  * `pop()`: Checks `isEmpty()` (`top == -1`), retrieves `data[top]`, decrements `top`, and returns the value in $O(1)$ time.
  * `peek()`: Returns `data[top]` without modifying `top` in $O(1)$ time.
* **Error Handling:** Prints an overflow message when pushing to a full stack, and prints an underflow message while returning `Integer.MIN_VALUE` when popping or peeking an empty stack.

### `ArrayQueue` (FIFO — First-In, First-Out)
* **How it works:** Uses a circular array with `front` (oldest element), `rear` (newest element), and `size` (active element count). Modulo arithmetic (`% capacity`) wraps pointers back to index `0` when they reach the end of the array, reusing slots freed by previous `dequeue()` calls without shifting elements.
* **Core Operations:**
  * `enqueue(int x)`: Checks `isFull()` (`size == capacity`), advances `rear = (rear + 1) % capacity`, inserts `x`, and increments `size` in $O(1)$ time.
  * `dequeue()`: Checks `isEmpty()` (`size == 0`), reads `data[front]`, advances `front = (front + 1) % capacity`, decrements `size`, and returns the value in $O(1)$ time.
  * `peek()`: Returns `data[front]` without modifying pointers or `size` in $O(1)$ time.
* **Error Handling:** Prints an overflow message when enqueuing to a full queue, and prints an underflow message while returning `Integer.MIN_VALUE` when dequeuing or peeking an empty queue.

---

## 3. How to Compile and Run

```bash
# Compile all source files
javac ArrayStack.java ArrayQueue.java LabTestRunner.java

# Run the automated test harness with assertions enabled
java -ea LabTestRunner 

(or run run-test.bat)
```

## 4. Manual Tracing
Assume capacity = 3 for both structures and use your initial state (top = -1 for ArrayStack; front = 0, rear = -1, size = 0 for ArrayQueue). For the queue trace, A and B are represented as integer IDs (e.g., 1 for A, 2 for B) since enqueue(int x) takes an int.

### Stack Trace (PUSH 10 → PUSH 20 → POP)
Initial state: top = -1, data = [0, 0, 0] (empty)

1. PUSH 10: isFull() is false (-1 != 2) → top becomes 0, data[0] = 10 → active elements (bottom → top): [10], top = 0

2. PUSH 20: isFull() is false (0 != 2) → top becomes 1, data[1] = 20 → active elements (bottom → top): [10, 20], top = 1

3. POP: isEmpty() is false (1 != -1) → reads data[1] (20), top decrements to 0 → returns 20, active elements (bottom → top): [10], top = 0

###  Queue Trace (ENQUEUE A → ENQUEUE B → DEQUEUE)
Initial state: front = 0, rear = -1, size = 0, data = [0, 0, 0] (empty)

1. ENQUEUE A (1): isFull() is false (0 != 3) → rear = (-1 + 1) % 3 = 0, data[0] = 1, size = 1 → active elements (front → rear): [1], front = 0, rear = 0, size = 1

2. ENQUEUE B (2): isFull() is false (1 != 3) → rear = (0 + 1) % 3 = 1, data[1] = 2, size = 2 → active elements (front → rear): [1, 2], front = 0, rear = 1, size = 2

3. DEQUEUE: isEmpty() is false (2 != 0) → reads data[0] (1), front = (0 + 1) % 3 = 1, size = 1 → returns 1, active elements (front → rear): [2], front = 1, rear = 1, size = 1

## 5. Evidence Table

| Test Case | Input/Action | Expected | Actual Result |
| :--- | :--- | :--- | :--- |
| Pop from Empty stack | Call `pop()` and `peek()` on empty ArrayStack | Underflow/empty message printed; | Stack Underflow: cannot pop; Stack is empty: nothing to peek; pop()=-2147483648, peek()=-2147483648 |
| Push then inspect | Push 10, 20 to stack, then inspect | stack.peek() returns 20 and display() shows current order | Stack (bottom -> top): 10, 20; peek()=20 |
| Fill to capacity in stack | Fill capacity then `push(40)` | isFull() is true; print overflow error w/o changes | Push 30 to fill capacity, then push 40 (overflow): Stack (bottom -> top): 10, 20, 30; Stack Overflow: cannot push 40 |
| Pop and drain items | Pop all items from stack (30, 20, 10) | Stack outputs strict LIFO (30, 20, 10) |  popped=30 (expected 30); popped=20 (expected 20); popped=10 (expected 10); Stack: [empty] |
| Dequeue from empty queue | Call `dequeue()` and `peek()` on empty ArrayQueue | Underflow/empty message printed; | Underflow: cannot dequeue; Queue is empty: nothing to peek; dequeue()=-2147483648,; peek()=-2147483648 |
| Enqueue then inspect | Push 100, 200 to queue, then inspect | queue.peek() returns 100 and display() shows current order | Queue (front -> rear): 100, 200; peek()=100 |
| Fill to capacity in queue | Fill capacity then `enqueue(400)` | isFull() is true; print overflow error w/o changes | Queue (front -> rear): 100, 200, 300; Queue Overflow: cannot enqueue 400 |
| Dequeue then Drain all items | dequeue/wrap-around and drain queue (200, 300, 400) | queue outputs strict FIFO (200, 300, 400); both end with isEmpty() == true | Queue (front -> rear): 200, 300, 400; dequeued=200 (expected 200); dequeued=300 (expected 300); dequeued=400 (expected 400); Queue: [empty] |

## 6. AI-Use Declaration

- Instructor-Approved Tool & Model: OpenCode

### Prompts Used:

- Act as a Java tutor. Help me design pseudocode for Stacks and Queues Using Arrays and Objects. Do not write full code until I explain the algorithm back to you.


### AI Suggestions Adopted:

- Tracking top (-1 when empty) for ArrayStack and tracking front, rear, and size with modulo wrapping (% capacity) for ArrayQueue

- Returning Integer.MIN_VALUE as an underflow sentinel on pop(), dequeue(), and peek() when empty, paired with explicit error messages

### Independent Verification: 
I traced PUSH 10 -> PUSH 20 -> POP and ENQUEUE -> ENQUEUE -> DEQUEUE by hand, verified every boundary condition (isEmpty(), isFull(), wrap-around, overflow, and underflow), and ran LabTestRunner with assertions enabled (java -ea LabTestRunner) while reviewing every line of code to ensure I can explain and defend it.

## 7. Viva Question

Why does a circular queue prevent wasted array space after dequeues? 
- In a non-circular array queue, every dequeue moves front forward and every enqueue moves rear forward. Once rear reaches capacity - 1, the queue reports overflow even if earlier slots at the front are now empty—wasting that space unless you shift elements in O(n) time.A circular queue solves this in O(1) time by wrapping both pointers around the array using modulo arithmetic: rear = (rear + 1) % capacity and front = (front + 1) % capacity. Once an operation passes the isFull or isEmpty check and updates the pointer, rear can wrap back to index 0 to reuse freed front slots while front continues chasing it in FIFO order, and size keeps full versus empty unambiguous.
