# Deadlock Simulation Report (Bank Account Transfer)
## Name: Chork Ratanakdavid
## ID: e20221642
## Class: I4-GIC-A

## 1. Introduction

Deadlock occurs when two or more threads are waiting for resources held by each other, causing the program to stop. This report demonstrates a simple deadlock simulation using a bank account transfer example in Java.

---

## 2. Objective

* Understand the concept of deadlock
* Simulate deadlock using two bank accounts
* Apply semaphore mutex locks
* Observe deadlock and safe transfer

---

## 3. Description of Simulation

### 3.1 Deadlock Version

* Two shared accounts: Account1 and Account2
* Two threads transfer money in opposite order
* Thread 1 locks Account1 then Account2
* Thread 2 locks Account2 then Account1
* Result: Both threads wait indefinitely → **deadlock**

### 3.2 Safe Version

* Threads lock accounts in the same order
* Thread 1 completes transfer first
* Thread 2 runs after
* Result: Program finishes normally → **no deadlock**

---

## 4. Implementation Overview

* Each account has a semaphore mutex
* Critical section contains the transfer operation
* Threads acquire locks before performing transfer
* Delay added in deadlock version to increase chance of deadlock

---

## 5. Result

### Deadlock Version

![alt text](image-1.png)

### Safe Version


![alt text](image.png)


---

## 6. Conclusion

* Deadlock occurs when threads acquire locks in different order
* Deadlock can be prevented by acquiring locks in the same order
* Semaphore mutex ensures mutual exclusion in critical sections
* Understanding deadlock is important for designing safe concurrent programs
