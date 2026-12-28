/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author hmyda
 */
public class HDD extends Storage {
    
    private int rpm;
    private String interfaceType;

    public HDD(String deviceName, int totalCapacity, int rpm, String interfaceType) {
        super(deviceName, totalCapacity);
        this.rpm = rpm;
        this.interfaceType = interfaceType;
    }

    
    @Override
    public void readData(int amount) {
        System.out.println("[HDD] Reading " + amount + " GB... (Speed: Slow ~100 MB/s | RPM: " + rpm + ")");
    }

    @Override
    public void writeData(int amount) {
        System.out.println("[HDD] Writing " + amount + " GB... (Speed: Slow ~100 MB/s | RPM: " + rpm + ")");
    }

    @Override
    public void displaySpecs() {
        super.displaySpecs(); 
        System.out.println("  Type: HDD");
        System.out.println("  RPM: " + rpm);
        System.out.println("  Interface: " + interfaceType);
    }

    // Getters
    public int getRpm() {
        return rpm;
    }

    public String getInterfaceType() {
        return interfaceType;
    }
}