/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.util.ArrayList;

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

        // New: Initialize the peripherals list
        this.peripherals = new ArrayList<>();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public CPU getCpu() {
        return cpu;
    }

    public void setCpu(CPU cpu) {
        this.cpu = cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public void setRam(RAM ram) {
        this.ram = ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public boolean PowerState() {
        return powerState;
    }

    public void setPowerState(boolean powerState) {
        this.powerState = powerState;
    }

    // Change computer status
    public void powerOn() {

        if (powerState) {
            System.out.println("Computer " + model + " is on");
            return;
        }

        powerState = true;
        System.out.println("Computer " + model + " is on");
    }

    public void shutDown() {

        if (!powerState) {
            System.out.println("Computer " + model + " is off");
            return;
        }

        powerState = false;
        System.out.println("Computer " + model + " is off");
    }

    public void displaySpecs() {
        System.out.println("=================================");
        System.out.println("Computer Model:" + model);
        System.out.println();

        cpu.displaySpecs();
        ram.displayMemoryInfo();
        storage.displaySpecs();

        System.out.println("=================================");
    }

    // New: Connect a peripheral device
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

    // New: Disconnect a peripheral device
    public void disconnectPeripheral(Connectable device) {

        if (device == null || !peripherals.contains(device)) {
            System.out.println("Device is not connected!");
            return;
        }

        device.disconnect();
        peripherals.remove(device);
    }

    // New: Display all connected peripheral devices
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
// NEW Hardware Upgrade Methods

    public void upgradeCPU(CPU newCPU) throws HardwareException {

        if (powerState) {
            throw new HardwareException("Cannot upgrade CPU while computer is ON!");
        }

        if (newCPU == null) {
            throw new HardwareException("CPU cannot be null!");
        }

        this.cpu = newCPU;
        System.out.println("CPU upgraded successfully!");
    }

    public void upgradeRAM(RAM newRAM) throws HardwareException {

        if (powerState) {
            throw new HardwareException("Cannot upgrade RAM while computer is ON!");
        }

        if (newRAM == null) {
            throw new HardwareException("RAM cannot be null!");
        }

        this.ram = newRAM;
        System.out.println("RAM upgraded successfully!");
    }

    public void upgradeStorage(Storage newStorage) throws HardwareException {

        if (powerState) {
            throw new HardwareException("Cannot upgrade Storage while computer is ON!");
        }

        if (newStorage == null) {
            throw new HardwareException("Storage cannot be null!");
        }

        this.storage = newStorage;
        System.out.println("Storage upgraded successfully!");
    }
}

