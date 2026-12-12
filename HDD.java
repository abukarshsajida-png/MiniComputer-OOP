/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author hmyda
 */
public class HDD extends Storage{
    private int rpm;

    public HDD(String deviceName, int totalCapacity, int rpm) {
        super(deviceName, totalCapacity);
        this.rpm = rpm;
    }

    @Override
    public void read() {
        System.out.println("Reading data from HDD...");
        System.out.println("Access Speed: Slow");
    }

    @Override
    public void write() {
        System.out.println("Writing data to HDD...");
        System.out.println("Access Speed: Slow");
    }

    public int getRpm() {
        return rpm;
    }
    
}
