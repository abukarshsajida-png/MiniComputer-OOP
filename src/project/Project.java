/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Project {

    private static Computer computer;
    private static final Scanner scanner = new Scanner(System.in);

    // Peripheral devices
    private static Printer printer;
    private static Keyboard keyboard;

    public static void main(String[] args) {

        CPU cpu = new CPU("Intel Core i7", 8, 3.6);
        RAM ram = new RAM(64); 
        Storage storage = new HDD("Samsung HDD", 16, 7200, "SATA");

        computer = new Computer("hp", cpu, ram, storage, false);

        printer = new Printer("HP Printer");
        keyboard = new Keyboard("USB");

        System.out.println("==========================================");
        System.out.println("  MiniComputer Simulator - Phase 3");
        System.out.println("==========================================\n");

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> computer.powerOn();
                case 2 -> computer.shutDown();
                case 3 -> computer.displaySpecs();
                case 4 -> {
                    if (computer.PowerState()) {
                        System.out.println("Computer is ON");
                    } else {
                        System.out.println("Computer is OFF");
                    }
                }
                case 5 -> handleRAMOperations();
                case 6 -> handleStorageOperations();
                case 7 -> handlePeripheralOperations();
                case 8 -> handleHardwareUpgrades();
                case 9 -> computer.displayPeripherals();
                
                // ===== خيارات المرحلة 3 الجديدة =====
                case 10 -> handleCreateProgram();
                case 11 -> handleRunProgram();
                case 12 -> listStoredPrograms();
                case 13 -> handlePolymorphismDemo();
                
                case 14 -> {
                    System.out.println("\nExiting MiniComputer Simulator. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("-----------------------------------------");
        System.out.println("  1. Power ON");
        System.out.println("  2. Shut Down");
        System.out.println("  3. Display Specifications");
        System.out.println("  4. Display Power Status");
        System.out.println("  5. RAM Operations (Allocate/Release)");
        System.out.println("  6. Storage Operations (Store/Remove)");
        System.out.println("  7. Peripheral Operations");
        System.out.println("  8. Hardware Upgrades");
        System.out.println("  9. Display Connected Peripherals");
        System.out.println("  10. Create New Program (Phase 3)");
        System.out.println("  11. Run Program (Phase 3)");
        System.out.println("  12. List Stored Programs (Phase 3)");
        System.out.println("  13. Polymorphism Demo (Phase 2)");
        System.out.println("  14. Exit");
        System.out.println("-----------------------------------------");
    }

    // ===== RAM Operations =====
    private static void handleRAMOperations() {
        System.out.println("\n--- RAM Operations ---");
        System.out.println("1. Allocate Memory");
        System.out.println("2. Release Memory");
        System.out.println("3. Display RAM Info");
        System.out.println("4. Display Memory Cells (Phase 3)");

        int subChoice = getIntInput("Choose: ");

        if (subChoice == 1) {
            int amount = getIntInput("Enter amount to allocate (MB): ");
            computer.getRam().allocateMemory(amount);
        } else if (subChoice == 2) {
            int amount = getIntInput("Enter amount to release (MB): ");
            computer.getRam().releaseMemory(amount);
        } else if (subChoice == 3) {
            computer.getRam().displayMemoryInfo();
        } else if (subChoice == 4) {
            computer.getRam().displayMemoryCells();
        } else {
            System.out.println("Invalid option.");
        }
    }

    // ===== Storage Operations =====
    private static void handleStorageOperations() {
        System.out.println("\n--- Storage Operations ---");
        System.out.println("1. Display Storage Info");
        System.out.println("2. Display Stored Programs");
        System.out.println("3. Delete Program");

        int subChoice = getIntInput("Choose: ");

        if (subChoice == 1) {
            computer.getStorage().displaySpecs();
        } else if (subChoice == 2) {
            computer.getStorage().displayStoredPrograms();
        } else if (subChoice == 3) {
            int programId = getIntInput("Enter program ID to delete: ");
            computer.getStorage().deleteProgram(programId);
        } else {
            System.out.println("Invalid option.");
        }
    }

    // ===== Peripheral Operations =====
    private static void handlePeripheralOperations() {
        System.out.println("\n--- Peripheral Operations ---");
        System.out.println("1. Connect Printer");
        System.out.println("2. Disconnect Printer");
        System.out.println("3. Connect Keyboard");
        System.out.println("4. Disconnect Keyboard");

        int choice = getIntInput("Choose: ");

        switch (choice) {
            case 1 -> computer.connectPeripheral(printer);
            case 2 -> computer.disconnectPeripheral(printer);
            case 3 -> computer.connectPeripheral(keyboard);
            case 4 -> computer.disconnectPeripheral(keyboard);
            default -> System.out.println("Invalid option.");
        }
    }

    // ===== Hardware Upgrade Operations =====
    private static void handleHardwareUpgrades() {
        System.out.println("\n--- Hardware Upgrades ---");
        System.out.println("1. Upgrade CPU");
        System.out.println("2. Upgrade RAM");
        System.out.println("3. Upgrade Storage");

        int choice = getIntInput("Choose: ");

        try {
            switch (choice) {
                case 1 -> {
                    CPU newCPU = new CPU("Intel Core i9", 16, 5.0);
                    computer.upgradeCPU(newCPU);
                }
                case 2 -> {
                    RAM newRAM = new RAM(128);
                    computer.upgradeRAM(newRAM);
                }
                case 3 -> {
                    System.out.println("1. Upgrade to HDD");
                    System.out.println("2. Upgrade to SSD");
                    int storageChoice = getIntInput("Choose: ");
                    int capacity = getIntInput("Enter storage capacity (Programs): ");

                    if (storageChoice == 1) {
                        Storage newStorage = new HDD("New HDD", capacity, 7200, "SATA");
                        computer.upgradeStorage(newStorage);
                    } else if (storageChoice == 2) {
                        Storage newStorage = new SSD("New SSD", capacity, "NVMe");
                        computer.upgradeStorage(newStorage);
                    } else {
                        System.out.println("Invalid option.");
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (HardwareException e) {
            System.out.println("Hardware Error: " + e.getMessage());
        }
    }

    private static void handleCreateProgram() {
        System.out.println("\n--- Create New Program ---");

        if (!computer.PowerState()) {
            System.out.println("Error: Computer must be ON to create programs.");
            return;
        }

        System.out.print("Enter program name: ");
        String name = scanner.nextLine().trim();
        Program program = new Program(name);

        System.out.println("Enter instructions (opcode operand). Type 'HALT' to stop:");
        System.out.println("Supported opcodes: LOAD, ADD, SUB, DIV, STORE, PRINT, HALT");

        while (true) {
            System.out.print("  Opcode: ");
            String opcode = scanner.nextLine().trim().toUpperCase();

            int operand = 0;
            if (!opcode.equals("HALT") && !opcode.equals("PRINT")) {
                System.out.print("  Operand: ");
                operand = getIntInput("    Value: ");
            }

            Instruction inst = new Instruction(opcode, operand);
            program.addInstruction(inst);

            if (opcode.equals("HALT")) {
                break;
            }
        }

        try {
            computer.getStorage().write(program);
            System.out.println("Program '" + name + "' created and stored successfully!");
            System.out.println("Program ID: " + program.getId());
        } catch (StorageFullException e) {
            System.out.println("Storage Error: " + e.getMessage());
        }
    }

    private static void handleRunProgram() {
        System.out.println("\n--- Run Program ---");

        int programId = getIntInput("Enter program ID to run: ");

        try {
            computer.runProgram(programId);
            System.out.println("\nProgram completed successfully!");
        } catch (ComputerPoweredOffException e) {
            System.err.println("Power Error: " + e.getMessage());
            System.out.println("Tip: Use option 1 to turn on the computer.");
        } catch (InsufficientMemoryException e) {
            System.err.println("Memory Error: " + e.getMessage());
            System.out.println("Tip: Upgrade RAM or free memory.");
        } catch (InvalidInstructionException e) {
            System.err.println("Instruction Error: " + e.getMessage());
            System.out.println("Tip: Check the program for typos or unsupported opcodes.");
        } catch (InvalidMemoryAddressException e) {
            System.err.println("Address Error: " + e.getMessage());
        } catch (ComputerException e) {
            System.err.println("Computer Error: " + e.getMessage());
        } finally {
            System.out.println("--- Operation finished ---");
        }
    }

    private static void listStoredPrograms() {
        System.out.println("\n--- Stored Programs ---");
        computer.getStorage().displayStoredPrograms();
    }

    private static void handlePolymorphismDemo() {
        System.out.println("\n--- Polymorphism Demo ---");
        System.out.println("Creating HDD and SSD with same capacity...");

        Storage[] devices = {
            new HDD("WD Blue HDD", 100, 7200, "SATA"),
            new SSD("Samsung 970 SSD", 100, "NVMe")
        };

        for (Storage device : devices) {
            System.out.println("\n" + "=".repeat(40));
            device.displaySpecs();
            device.writeData(50); 
            device.readData(30);
        }
        System.out.println("\n" + "=".repeat(40));
        System.out.println("Notice how each device type responds differently!");
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
}