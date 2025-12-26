# PIN Validation System (Java)

This project is a simple **PIN validation system** implemented in Java that simulates a **mobile phone lock mechanism**.  
It restricts access after multiple incorrect PIN attempts and applies a **progressive lock delay** for security.

---

## Features

- Allows **3 PIN attempts** per cycle
- Locks the phone after failed attempts
- Two lock delay strategies implemented:
  - **Exponential Backoff (Double Delay)**
  - **Linear Increment Delay**
- Uses loops, conditionals, and exception handling
- Beginner-friendly and interview-ready logic

---


### Exponential Backoff (Double Delay)

After each failed cycle, the lock duration **doubles**:

**Logic Used:**
- 1) duration *= 2;
- 2) int duration = lockCount * 1000;
     lockCount++;


