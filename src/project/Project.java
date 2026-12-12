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
// NEW
public class Project {

    private static Computer computer;
    private static final Scanner scanner = new Scanner(System.in);

    // NEW: Peripheral devices
    private static Printer printer;
    private static Keyboard keyboard;

    public static void main(String[] args) {

        CPU cpu = new CPU("Intel Core i7", 8, 3.6);
        RAM ram = new RAM(1);
        Storage storage = new HDD("Samsung HDD", 16, 7200,"");

        computer = new Computer("hp", cpu, ram, storage, false);

        // NEW: Create peripheral devices
        printer = new Printer("HP Printer");
        keyboard = new Keyboard("USB");

        System.out.println("==========================================");
        // NEW
        System.out.println("  MiniComputer Simulator - Phase 2");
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
                    if (computer.PowerState() == true) {
                        System.out.println("computer is on");
                    } else {
                        System.out.println("computer is off");
                    }
                }

                case 5 -> handleRAMOperations();

                // MODIFIED: Storage operations now handle exceptions
                case 6 -> handleStorageOperations();

                // NEW: Peripheral operations
                case 7 -> handlePeripheralOperations();

                // NEW: Hardware upgrade operations
                case 8 -> handleHardwareUpgrades();

                // NEW: Display connected peripherals
                case 9 -> computer.displayPeripherals();

                // MODIFIED: Exit moved to option 10
                case 10 -> {
                    System.out.println("\nExiting MiniComputer Simulator. Goodbye!");
                    running = false;
                }

                default -> System.out.println("Invalid choice! Please try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    // ===== Menu =====
    private static void displayMenu() {

        System.out.println("-----------------------------------------");
        System.out.println("  1. Power ON");
        System.out.println("  2. Shut Down");
        System.out.println("  3. Display Specifications");
        System.out.println("  4. Display Power Status");
        System.out.println("  5. RAM Operations (Allocate/Release)");
        System.out.println("  6. Storage Operations (Store/Remove)");

        // NEW
        System.out.println("  7. Peripheral Operations");
        System.out.println("  8. Hardware Upgrades");
        System.out.println("  9. Display Connected Peripherals");
        System.out.println("  10. Exit");

        System.out.println("-----------------------------------------");
    }

    // ===== RAM Operations =====
    private static void handleRAMOperations() {

        System.out.println("\n--- RAM Operations ---");
        System.out.println("1. Allocate Memory");
        System.out.println("2. Release Memory");
        System.out.println("3. Display RAM Info");

        int subChoice = getIntInput("Choose: ");

        if (subChoice == 1) {
            int amount = getIntInput("Enter amount to allocate (MB): ");
            computer.getRam().allocateMemory(amount);

        } else if (subChoice == 2) {
            int amount = getIntInput("Enter amount to release (MB): ");
            computer.getRam().releaseMemory(amount);

        } else if (subChoice == 3) {
            computer.getRam().displayMemoryInfo();

        } else {
            System.out.println("Invalid option.");
        }
    }

    
// ===== Storage Operations =====
    private static void handleStorageOperations() {

        System.out.println("\n--- Storage Operations ---");
        System.out.println("1. Store Data");
        System.out.println("2. Remove Data");
        System.out.println("3. Display Storage Info");

        // NEW
        System.out.println("4. Read Data");
        System.out.println("5. Write Data");

        int subChoice = getIntInput("Choose: ");

        if (subChoice == 1) {

            int amount = getIntInput("Enter data size to store (GB): ");

            // NEW: Handle StorageFullException
            try {
                computer.getStorage().storeData(amount);

            } catch (StorageFullException e) {
                System.out.println("Storage Error: " + e.getMessage());
            }

        } else if (subChoice == 2) {

            int amount = getIntInput("Enter data size to remove (GB): ");
           // computer.getStorage().removeData(amount);

        } else if (subChoice == 3) {

            computer.getStorage().displaySpecs();

        // NEW: Runtime Polymorphism
        } else if (subChoice == 4) {

           // computer.getStorage().read();

        // NEW: Runtime Polymorphism
        } else if (subChoice == 5) {

            //computer.getStorage().write();

        } else {
            System.out.println("Invalid option.");
        }
    }

    // NEW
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

    // NEW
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
                    RAM newRAM = new RAM(2);
                    computer.upgradeRAM(newRAM);
                }

                case 3 -> {

                    System.out.println("1. Upgrade to HDD");
                    System.out.println("2. Upgrade to SSD");

                    int storageChoice = getIntInput("Choose: ");
                    int capacity = getIntInput("Enter storage capacity (GB): ");

                    if (storageChoice == 1) {

                        Storage newStorage =
                                new HDD("New HDD", capacity, 7200,"");

                        computer.upgradeStorage(newStorage);

                    } else if (storageChoice == 2) {

                        Storage newStorage =
                                new SSD("New SSD", capacity, "NVMe");

                        computer.upgradeStorage(newStorage);

                    } else {
                        System.out.println("Invalid option.");
                    }
                }

                default -> System.out.println("Invalid option.");
            }

        } catch (HardwareException e) {

            // NEW: Handle hardware upgrade errors
            System.out.println("Hardware Error: " + e.getMessage());
        }
    }

    // ===== Helper Method: Safe Integer Input =====
    private static int getIntInput(String prompt) {

        System.out.print(prompt);

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

}
