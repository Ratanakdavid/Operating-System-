# Multi-Threaded Banking System Report

- **Name**: CHORK Ratanakdavid 
- **ID**: e20221642


**Date:** December 24, 2025  
**Course:** Operating System (I4_ITC)  
**Topic:** Multi-Threading with Java

---

## Overview

This project demonstrates a multi-threaded banking system implemented in Java. The system simulates concurrent banking operations performed by multiple threads, showcasing thread synchronization and race condition prevention.

---

## System Architecture

### 1. **Bank.java**
The core banking class that manages account operations and ensures thread safety.

#### Components:
- **Balance**: Private double variable storing the account balance (initialized to $1000)
- **Random**: Random number generator for simulating various transactions

#### Methods:

| Method | Description | Thread-Safe |
|--------|-------------|-------------|
| `deposit(double amount)` | Adds money to the account | ✓ Synchronized |
| `withdraw(double amount)` | Removes money from the account (with validation) | ✓ Synchronized |
| `transfer(double amount)` | Simulates money transfer operations | ✓ Synchronized |
| `getBalance()` | Returns current account balance | ✓ Synchronized |
| `run()` | Executes 5 random transactions per thread | - |

### 2. **Main.java**
Entry point of the application that creates and manages multiple threads.

#### Functionality:
- Creates a single `Bank` instance
- Spawns 3 concurrent threads (Thread1, Thread2, Thread3)
- Each thread executes the `run()` method
- Waits for all threads to complete using `join()`

---

## Features

### 1. **Deposit Operations**
- Adds specified amount to account balance
- Validates positive amounts
- Displays transaction confirmation with updated balance

### 2. **Withdraw Operations**
- Removes specified amount from account
- Checks for sufficient funds before withdrawal
- Prevents overdraft situations
- Shows failure message if insufficient balance

### 3. **Transfer Operations**
- Simulates money transfer functionality
- Validates sufficient funds
- Provides transaction status feedback

### 4. **Balance Inquiry**
- Allows threads to check current balance
- Read-only operation (still synchronized for consistency)

---

## Thread Safety Mechanisms

### Synchronization Strategy
All critical sections are protected using the `synchronized` keyword:

```java
public synchronized void deposit(double amount) {
    // Critical section protected
}

public synchronized boolean withdraw(double amount) {
    // Critical section protected
}
```

### Why Synchronization is Critical
Without synchronization, the following issues could occur:
- **Race Conditions**: Multiple threads modifying balance simultaneously
- **Lost Updates**: One thread's update overwriting another's
- **Inconsistent State**: Balance reading during write operations
- **Data Corruption**: Unpredictable account balance values

### Synchronization Benefits
- ✓ Ensures atomic operations
- ✓ Prevents concurrent modification
- ✓ Maintains data consistency
- ✓ Provides visibility guarantees across threads

---

## Execution Flow

1. **Initialization**: Create Bank instance with $100 balance
2. **Thread Creation**: Spawn 3 threads sharing the same Bank instance
3. **Concurrent Execution**: Each thread performs 5 random operations:
   - Random operation type (deposit/withdraw/transfer/check balance)
   - Random amount between $10-$110
   - Random delay (100-600ms) between operations
4. **Synchronization**: Threads acquire locks before modifying balance
5. **Completion**: Main thread waits for all threads to finish

---

## Compilation and Execution

### Compile:
```bash
javac Bank.java Main.java
```

### Run:
```bash
java Main
```

### Expected Output Example:
```
Thread1 started
Thread2 started
Thread3 started
Thread1 deposited $45.32 | New Balance: $1045.32
Thread2 withdrew $78.91 | New Balance: $966.41
Thread3 checked balance: $966.41
Thread1 transfer successful | Balance: $902.15
Thread2 failed to withdraw $950.00 | Insufficient funds! Balance: $902.15
...
Thread1 finished
Thread2 finished
Thread3 finished
```

---

## Technical Specifications

### Language & Version
- **Language**: Java
- **Threading Model**: Java Threading API (`java.lang.Thread`)
- **Synchronization**: Intrinsic locks (synchronized methods)

### Key Concepts Demonstrated
1. **Multi-threading**: Concurrent execution with multiple threads
2. **Thread Synchronization**: Using synchronized keyword
3. **Critical Section Protection**: Preventing race conditions
4. **Thread Lifecycle**: start(), join(), and thread completion
5. **Lambda Expressions**: Modern Java thread creation syntax
6. **Exception Handling**: InterruptedException handling

### Random Transaction Distribution
- **Operation Types**: 4 (deposit, withdraw, transfer, balance check)
- **Amount Range**: $10 - $110
- **Delay Range**: 100ms - 600ms
- **Transactions per Thread**: 5
- **Total Transactions**: 15 (3 threads × 5 operations)

---

## Observations

### Thread Behavior
- Threads execute concurrently but access shared resource sequentially (due to synchronization)
- Output order is non-deterministic due to thread scheduling
- Balance remains consistent despite concurrent access
- No race conditions or data corruption observed

### Performance Considerations
- Synchronization adds overhead but ensures correctness
- Threads may wait for lock acquisition (blocking)
- Random delays simulate realistic transaction processing time

---

## Potential Enhancements

1. **Multiple Accounts**: Extend to support multiple bank accounts
2. **Deadlock Prevention**: Implement account-to-account transfers with proper lock ordering
3. **Transaction History**: Log all transactions with timestamps
4. **Concurrency Utilities**: Use `ReentrantLock` for more control
5. **Thread Pool**: Implement using `ExecutorService` for better resource management
6. **Bank Statement**: Generate periodic account statements
7. **Interest Calculation**: Add automated interest computation
8. **Transaction Types**: Support more operation types (loan, investment, etc.)

---

## Conclusion

This multi-threaded banking system successfully demonstrates:
- ✓ Proper thread synchronization
- ✓ Race condition prevention
- ✓ Concurrent transaction processing
- ✓ Thread-safe shared resource management
- ✓ Real-world banking operations simulation

The implementation provides a solid foundation for understanding operating system concepts related to multi-threading, synchronization, and concurrent programming in Java.

---

## Files
- `Bank.java` - Banking logic with synchronized methods
- `Main.java` - Application entry point with thread management
- `REPORT.md` - This documentation file

## RUN

 - javac Bank.java Main.java
- >> java Main
- Thread2 started
- Thread3 started
- Thread1 started
- Thread2 deposited $47.61873060514327 | New Balance: $147.61873060514327
- Thread1 initiated transfer of $32.47073053810978
- Thread1 transfer successful | Balance: $115.- 1480000670335
- Thread3 initiated transfer of $34.04238989378188
- Thread3 transfer successful | Balance: $81.10561017325162
- Thread1 initiated transfer of $47.6301540172235
- Thread1 transfer successful | Balance: $33.47545615602812
- Thread2 checked balance: $33.47545615602812
- Thread2 failed to withdraw $97.60103439265222 | Insufficient funds! Balance: $33.47545615602812
- Thread3 withdrew $25.517260722124693 | New Balance: $7.95819543390343
- Thread1 initiated transfer of $34.22501646530382
- Thread1 transfer failed | Insufficient funds!
- Thread2 failed to withdraw $57.11474442028689 | Insufficient funds! Balance: $7.95819543390343
- Thread3 initiated transfer of $88.94793867541456
- Thread3 transfer failed | Insufficient funds!
- Thread3 checked balance: $7.95819543390343
- Thread3 deposited $13.861938823379308 | New Balance: $21.82013425728274
- Thread1 checked balance: $21.82013425728274
- Thread2 deposited $82.92739416498945 | New Balance: $104.74752842227218
- Thread3 finished
- Thread1 deposited $41.93664679193794 | New Balance: - $146.68417521421011
- Thread2 finished
- Thread1 finished
