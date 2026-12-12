/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author hmyda
 */
public class SSD extends Storage{
    private String interfaceType;

    public SSD(String deviceName, int totalCapacity, String interfaceType) {
        super(deviceName, totalCapacity);
        this.interfaceType = interfaceType;
    }

    @Override
    public void read() {
        System.out.println("Reading data from SSD...");
        System.out.println("Access Speed: Very Fast");
    }

    @Override
    public void write() {
        System.out.println("Writing data to SSD...");
        System.out.println("Access Speed: Very Fast");
    }

    public String getInterfaceType() {
        return interfaceType;
    }
}
