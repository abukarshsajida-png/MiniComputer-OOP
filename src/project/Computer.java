/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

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

    public Computer(String model, CPU cpu, RAM ram, Storage storage, boolean powerState) {
        this.model = model;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.powerState = powerState;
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

    //change status
    public void powerOn() {

        if (powerState) {
            System.out.println("Computer" + model + "is on");
            return;
        }
        powerState = true;
        System.out.println("Computer" + model + "is on");
    }

    public void shutDown() {

        if (!powerState) {
            System.out.println("Computer" + model + "is off");
            return;
        }
        powerState = false;
        System.out.println("Computer" + model + "is off");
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

}
