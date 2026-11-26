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

        public static void main(String[] args) {

            CPU cpu = new CPU("Intel Core i7", 8, 3.6, 0, 0);
            RAM ram = new RAM(1);
            Storage storage = new Storage("Samsung SSD", 16);
            computer = new Computer("hp", cpu, ram, storage, false);

            System.out.println("==========================================");
            System.out.println("  MiniComputer Simulator - Phase 1");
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
                        // computer.displayPowerStatus();
                        if (computer.PowerState() == true) {
                            System.out.println("computer is on");
                        } else {
                            System.out.println("computer is off");
                        }
                    }
                    case 5 -> handleRAMOperations();
                    case 6 -> handleStorageOperations();
                    case 7 -> {
                        System.out.println("\n👋 Exiting MiniComputer Simulator. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("❌ Invalid choice! Please try again.");
                }
                System.out.println();
            }
            scanner.close();
        }

        // ===== Menu =====
        private static void displayMenu() {
            System.out.println("─────────────────────────────────────────");
            System.out.println("  1. Power ON");
            System.out.println("  2. Shut Down");
            System.out.println("  3. Display Specifications");
            System.out.println("  4. Display Power Status");
            System.out.println("  5. RAM Operations (Allocate/Release)");
            System.out.println("  6. Storage Operations (Store/Remove)");
            System.out.println("  7. Exit");
            System.out.println("─────────────────────────────────────────");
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
            int subChoice = getIntInput("Choose: ");

            if (subChoice == 1) {
                int amount = getIntInput("Enter data size to store (GB): ");
                computer.getStorage().storeData(amount);
            } else if (subChoice == 2) {
                int amount = getIntInput("Enter data size to remove (GB): ");
                computer.getStorage().removeData(amount);
            } else if (subChoice == 3) {
                computer.getStorage().displaySpecs();
            } else {
                System.out.println("Invalid option.");
            }
        }

        // ===== Helper Method: Safe Integer Input =====
        private static int getIntInput(String prompt) {
            System.out.print(prompt);
            while (!scanner.hasNextInt()) {
                System.out.print(" Invalid input! Please enter a number: ");
                scanner.next();
            }
            int value = scanner.nextInt();
            scanner.nextLine();
            return value;
        }
    
}
