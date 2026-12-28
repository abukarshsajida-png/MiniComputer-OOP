/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Computer {

    private String model;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean powerState;

    // New: Store connected peripheral devices
    private ArrayList<Connectable> peripherals;

    public Computer(String model, CPU cpu, RAM ram, Storage storage, boolean powerState) {
        this.model = model;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.powerState = powerState;
        this.peripherals = new ArrayList<>();
    }

    // ===== Getters and Setters (كما هي) =====
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public CPU getCpu() { return cpu; }
    public void setCpu(CPU cpu) { this.cpu = cpu; }
    public RAM getRam() { return ram; }
    public void setRam(RAM ram) { this.ram = ram; }
    public Storage getStorage() { return storage; }
    public void setStorage(Storage storage) { this.storage = storage; }
    public boolean PowerState() { return powerState; }
    public void setPowerState(boolean powerState) { this.powerState = powerState; }

    // ===== Power Management (كما هي) =====
    public void powerOn() {
        if (powerState) {
            System.out.println("Computer " + model + " is already on");
            return;
        }
        powerState = true;
        System.out.println("Computer " + model + " is now ON");
    }

    public void shutDown() {
        if (!powerState) {
            System.out.println("Computer " + model + " is already off");
            return;
        }
        powerState = false;
        cpu.resetRegisters(); // تصفير مسجلات المعالج عند الإيقاف
        System.out.println("Computer " + model + " is now OFF");
    }

    // ===== Display Specs (كما هي) =====
    public void displaySpecs() {
        System.out.println("=================================");
        System.out.println("Computer Model: " + model);
        System.out.println("Power Status: " + (powerState ? "ON" : "OFF"));
        System.out.println();
        cpu.displaySpecs();
        ram.displayMemoryInfo();
        storage.displaySpecs();
        System.out.println("=================================");
    }

    // ===== Peripheral Management (كما هي) =====
    public void connectPeripheral(Connectable device) {
        if (device == null) {
            System.out.println("Invalid device!");
            return;
        }
        if (peripherals.contains(device)) {
            System.out.println("Device is already connected!");
            return;
        }
        peripherals.add(device);
        device.connect();
    }

    public void disconnectPeripheral(Connectable device) {
        if (device == null || !peripherals.contains(device)) {
            System.out.println("Device is not connected!");
            return;
        }
        device.disconnect();
        peripherals.remove(device);
    }

    public void displayPeripherals() {
        if (peripherals.isEmpty()) {
            System.out.println("No peripheral devices connected.");
            return;
        }
        System.out.println("Connected Peripheral Devices:");
        for (Connectable device : peripherals) {
            device.displayInfo();
            System.out.println("-------------------------");
        }
    }

    // ===== Hardware Upgrades (كما هي) =====
    public void upgradeCPU(CPU newCPU) throws HardwareException {
        if (powerState) throw new HardwareException("Cannot upgrade CPU while computer is ON!");
        if (newCPU == null) throw new HardwareException("CPU cannot be null!");
        this.cpu = newCPU;
        System.out.println("CPU upgraded successfully!");
    }

    public void upgradeRAM(RAM newRAM) throws HardwareException {
        if (powerState) throw new HardwareException("Cannot upgrade RAM while computer is ON!");
        if (newRAM == null) throw new HardwareException("RAM cannot be null!");
        this.ram = newRAM;
        System.out.println("RAM upgraded successfully!");
    }

    public void upgradeStorage(Storage newStorage) throws HardwareException {
        if (powerState) throw new HardwareException("Cannot upgrade Storage while computer is ON!");
        if (newStorage == null) throw new HardwareException("Storage cannot be null!");
        this.storage = newStorage;
        System.out.println("Storage upgraded successfully!");
    }

    // =====================================================
    // 🚀 PHASE 3: Program Execution & Management
    // =====================================================

    /**
     * تشغيل برنامج محفوظ في Storage
     * هذه الدالة هي "قلب" المرحلة الثالثة، حيث تنسق بين جميع المكونات.
     */
    public void runProgram(int programId) throws ComputerException {
        
        // 1. التحقق من أن الكمبيوتر يعمل (يرمي ComputerPoweredOffException)
        if (!powerState) {
            throw new ComputerPoweredOffException("Cannot run program! Computer is OFF.");
        }

        // 2. قراءة البرنامج من Storage
        Program program = storage.read(programId);
        if (program == null) {
            throw new InvalidInstructionException("Program with ID " + programId + " not found in storage!");
        }

        System.out.println("\nLoading program '" + program.getName() + "' into RAM...");

        // 3. التحقق من توفر ذاكرة كافية وحجزها (يرمي InsufficientMemoryException)
        int requiredMemory = program.getSize();
        if (!ram.allocateMemory(requiredMemory)) {
            // إذا فشل الحجز، نرمي استثناء مخصص
            throw new InsufficientMemoryException(
                "Not enough RAM! Required: " + requiredMemory + 
                " MB, Available: " + ram.getAvailableMemory() + " MB");
        }

        System.out.println("Program loaded successfully. Starting CPU execution...\n");

        // 4. تنفيذ البرنامج عبر CPU مع ضمان تحرير الذاكرة دائماً (finally block)
        try {
            cpu.runProgram(program, ram);
            System.out.println("\nProgram completed successfully.");
        } catch (InvalidInstructionException | InvalidMemoryAddressException e) {
            // إعادة رمي الاستثناء ليتم التعامل معه في الفئة الرئيسية (Project.java)
            throw e; 
        } finally {
            // 5. تحرير الذاكرة دائماً (سواء نجح التنفيذ أو فشل)
            ram.releaseMemory(requiredMemory);
            System.out.println("Memory released. Available RAM: " + ram.getAvailableMemory() + " MB");
        }
    }

    /**
     * عرض جميع البرامج المخزنة في Storage
     */
    public void listStoredPrograms() {
        System.out.println("\n--- Stored Programs in " + storage.getDeviceName() + " ---");
        // يمكن إضافة دالة في Storage لعرض البرامج، أو نستخدم HashMap هنا
        System.out.println("(Feature: List programs from Storage Map)");
    }
}