/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.HashMap;
import java.util.Map;

/**
 * @author admin
 */
public abstract class Storage {

    protected String deviceName;
    protected int totalCapacity;
    protected Map<Integer, Program> programs;

    public Storage(String deviceName, int totalCapacity) {
        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.programs = new HashMap<>();
    }

    // ===== Getters & Setters =====
    public String getDeviceName() { return deviceName; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }
    public int getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(int totalCapacity) { this.totalCapacity = totalCapacity; }

    public int getAvailableCapacity() {
        return totalCapacity - programs.size();
    }

    public int getUsedCapacity() {
        return programs.size();
    }

    public void displaySpecs() {
        System.out.println("Storage Specification");
        System.out.println("Device Name: " + deviceName);
        System.out.println("Total Capacity (Programs): " + totalCapacity);
        System.out.println("Used Capacity (Programs): " + getUsedCapacity());
        System.out.println("Available Capacity: " + getAvailableCapacity());
    }

    // ===== تخزين برنامج جديد =====
    public void write(Program newProgram) throws StorageFullException {
        if (newProgram == null) {
            System.out.println("[Storage] Error: Program is null!");
            return;
        }
        if (programs.size() >= totalCapacity) {
            throw new StorageFullException("Storage is full! Cannot store more programs.");
        }
        if (programs.containsKey(newProgram.getId())) {
            System.out.println("[Storage] Warning: Program with ID " + newProgram.getId() + " already exists. Overwriting...");
        }
        programs.put(newProgram.getId(), newProgram);
        System.out.println("Program '" + newProgram.getName() + 
                          "' (ID: " + newProgram.getId() + ") stored in " + deviceName);
    }

    public Program read(int programId) {
        Program program = programs.get(programId);
        if (program == null) {
            System.out.println("Program with ID " + programId + " not found in " + deviceName);
        }
        return program;
    }

    public boolean deleteProgram(int programId) {
        Program removed = programs.remove(programId);
        if (removed != null) {
            System.out.println("Program '" + removed.getName() + "' deleted from " + deviceName);
            return true;
        }
        System.out.println("Program not found for deletion.");
        return false;
    }

    public void displayStoredPrograms() {
        System.out.println("\n--- Programs in " + deviceName + " ---");
        if (programs.isEmpty()) {
            System.out.println("  (No programs stored)");
            return;
        }
        for (Program p : programs.values()) {
            System.out.println("  " + p);
        }
    }

    public abstract void readData(int amountInGB);
    public abstract void writeData(int amountInGB);
}