# Operating System Simulator

A simulation of operating system concepts implemented in Java using **Object-Oriented Programming (OOP)** principles.  
This project demonstrates **CPU scheduling**, **memory management**, and process execution in real-time with a GUI interface.

---

## Features

- **CPU Scheduling Algorithms:**
  - Multi-Level Feedback Queue (MLFQ)
  - Round Robin (RR)
  - First-Come-First-Serve (FCFS)

- **Memory Management:**
  - Best Fit allocation
  - Dynamic memory allocation and deallocation
  - Visual memory block representation

- **Process Management:**
  - Process creation, execution, and termination
  - Real-time progress tracking using **multithreading**
  - Waiting, ready, and running states
  - Each process runs in its own thread to simulate concurrent execution

- **GUI:**
  - Process state and progress bars
  - Memory block visualization
  - Interactive updates in real-time
 
  ![Description](https://github.com/phoenix0027/Operating-System-Simulator/blob/main/images/1.png)
  ![Description](https://github.com/phoenix0027/Operating-System-Simulator/blob/main/images/2.png)
  ![Description](https://github.com/phoenix0027/Operating-System-Simulator/blob/main/images/3.png)
  ![Description](https://github.com/phoenix0027/Operating-System-Simulator/blob/main/images/4.png)
  ![Description](https://github.com/phoenix0027/Operating-System-Simulator/blob/main/images/5.png)


---

## Object-Oriented Programming Concepts Used

- **Classes and Objects:** `Process`, `MLFQScheduler`, `BestFitMemoryAllocation`, `CPUSchedulerGUI`  
- **Encapsulation:** Private fields with getters/setters  
- **Inheritance & Polymorphism:** Can be extended to support multiple scheduling algorithms  
- **Abstraction:** Scheduler hides internal logic from the GUI  
- **Threading:** Real-time process execution simulation using Java Threads  

---

## Operating System Concepts Implemented

- **CPU Scheduling:** Simulates time-sharing with MLFQ and Round Robin  
- **Memory Management:** Best Fit allocation strategy  
- **Process States:** Ready, Running, Waiting, Terminated  
- **Real-Time Simulation:** Processes run for their burst time with GUI updates  

---

## Installation & Running

1. Clone the repository:  
```bash
git clone https://github.com/mihir1707/cpu-scheduler.git
