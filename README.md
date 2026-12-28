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
![Phase 1 UML](UMLIDiagram.png)
(umlexception.png)

## Key Features
- Create a computer with custom CPU, RAM, and Storage.
- Power ON/OFF with state management.
- Allocate/Release RAM with validation (prevents over-allocation).
- Store/Remove data with capacity checks.

## OOP Concepts Applied
- **Encapsulation:** Private attributes with controlled access.
- **Composition:** `Computer` contains `CPU`, `RAM`, and `Storage`.
- **Validation:** Methods return `boolean` to prevent invalid operations
**Phase:** 2
  ##  Phase 2: Hardware Specialization, Interfaces, and Polymorphism

In this phase, the system was extended to support different hardware implementations, peripheral devices, and hardware upgrades, demonstrating advanced OOP concepts.

### New Features Added
1. **Storage Hierarchy:** Redesigned `Storage` as an abstract class with concrete implementations `HDD` and `SSD`, featuring simulated speed differences.
2. **Peripheral Devices:** Introduced the `Connectable` interface, implemented by `Printer` and `Keyboard`.
3. **Peripheral Management:** The `Computer` class now manages a dynamic collection of connected devices.
4. **Hardware Upgrades:** Added the ability to upgrade CPU, RAM, and Storage, with strict validation (upgrades are only allowed when the computer is powered off).

###  OOP Design Explanation (Phase 2)
![Phase 2 UML](UMLIDiagram.png)
#### 1. Inheritance and Abstract Classes
- **Implementation:** The `Storage` class was converted into an `abstract class` containing common attributes (deviceName, totalCapacity) and abstract methods (`readData`, `writeData`). 
- **Benefit:** The `HDD` and `SSD` classes inherit from `Storage` and provide their own specific implementations for reading and writing (e.g., printing different simulated speeds). This enforces a common design while allowing specialized behavior.

#### 2. Interfaces
- **Implementation:** The `Connectable` interface was defined to represent shared capabilities for peripheral devices, containing methods like `connect()`, `disconnect()`, and `displayInfo()`.
- **Benefit:** Both `Printer` and `Keyboard` implement this interface. This allows the `Computer` class to interact with any peripheral device without needing to know its specific class type.

#### 3. Polymorphism (Runtime)
- **Implementation:** The `Computer` class stores peripherals in an `ArrayList<Connectable>` and interacts with storage using the abstract `Storage` type.
- **Benefit:** When calling `storage.writeData()` or `device.connect()`, the JVM dynamically determines the actual object type (e.g., SSD vs. HDD, or Printer vs. Keyboard) and executes the correct overridden method. This makes the system highly extensible.

#### 4. Encapsulation and State Validation
- **Implementation:** Hardware upgrade methods (`upgradeCPU`, `upgradeRAM`, `upgradeStorage`) check the `powerState` of the computer.
- **Benefit:** If the computer is ON, the methods throw a `HardwareException` or print an error, enforcing real-world rules and protecting the object's valid state.

###  How to Demonstrate Phase 2
1. **Polymorphism in Storage:** Create a computer with an `HDD`, perform a write operation, then upgrade it to an `SSD` (after shutting down) and perform the write operation again to see the different simulated speeds.
2. **Interface Implementation:** Connect a `Printer` and a `Keyboard` using the menu. Use the "Display Peripherals" option to see how the `Computer` handles them uniformly via the `Connectable` interface.
3. **Upgrade Validation:** Try to upgrade the RAM while the computer is ON to trigger the validation rule, then shut it down and upgrade successfully.

## Team
| Hala alsalameen | 231040 |
|------|------------|
| Sadeen hmedat| 241213 |

**Course:** Object-Oriented Programming | **University:** PPU | **Phase:** 1 +2
