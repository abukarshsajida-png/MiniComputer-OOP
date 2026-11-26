# MiniComputer – Phase 1
### Basic Computer System and Hardware Components

A Java console application developed for the **Object-Oriented Programming** course at **Palestine Polytechnic University** (Instructor: Dr. Mohammed Jabari).

## Overview
A simplified computer system simulator demonstrating core OOP concepts. The system models a computer using four main classes:
- **Computer:** Manages hardware components and power state.
- **CPU:** Stores specs and registers (Accumulator, Program Counter).
- **RAM:** Manages memory allocation with validation.
- **Storage:** Simulates data storage with capacity checks.

## UML Class Diagram
![Phase 1 UML](UMLDiagram.png)

## Key Features
- Create a computer with custom CPU, RAM, and Storage.
- Power ON/OFF with state management.
- Allocate/Release RAM with validation (prevents over-allocation).
- Store/Remove data with capacity checks.

## OOP Concepts Applied
- **Encapsulation:** Private attributes with controlled access.
- **Composition:** `Computer` contains `CPU`, `RAM`, and `Storage`.
- **Validation:** Methods return `boolean` to prevent invalid operations.

## How to Run
1. Clone or download this repository.
2. Open in any Java IDE (NetBeans, IntelliJ, Eclipse).
3. Run the `Project` class (contains the `main` method).

Or via terminal:
```bash
javac src/project/*.java
java -cp src project.Project
```

## Team
| Hala alsalameen | 231040 |
|------|------------|
| Sadeen hmedat| 241213 |

**Course:** Object-Oriented Programming | **University:** PPU | **Phase:** 1
