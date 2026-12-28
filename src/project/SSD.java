/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author hmyda
 */
public class SSD extends Storage {
    
    private String interfaceType; 

    public SSD(String deviceName, int totalCapacity, String interfaceType) {
        super(deviceName, totalCapacity);
        this.interfaceType = interfaceType;
    }

    
    @Override
    public void readData(int amountInGB) {
        System.out.println("[SSD] Reading " + amountInGB + " GB... (Speed: Very Fast ~500 MB/s via " + interfaceType + ")");
    }

    @Override
    public void writeData(int amountInGB) {
        System.out.println("[SSD] Writing " + amountInGB + " GB... (Speed: Very Fast ~500 MB/s via " + interfaceType + ")");
    }

    
    @Override
    public void displaySpecs() {
        super.displaySpecs(); 
        System.out.println("  Type: SSD");
        System.out.println("  Interface: " + interfaceType);
    }

    public String getInterfaceType() {
        return interfaceType;
    }
}