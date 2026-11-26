/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class Storage {

    private String deviceName;

    private int totalCapacity;
    private int usedCapacity;
    private int availableCapacity;

    public Storage(String deviceName,  int totalCapacity) {
        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public void setAvailableCapacity(int availableCapacity) {
        this.availableCapacity = availableCapacity;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public void setUsedCapacity(int usedCapacity) {
        this.usedCapacity = usedCapacity;
    }

    public void displaySpecs() {

        System.out.println("Storage Specifiction");
        System.out.println("Device Name :" + deviceName);
        System.out.println("Total Capacity :" + totalCapacity);
        System.out.println("Used Capacity :" + usedCapacity);
        System.out.println("Available Capacity :" + getAvailableCapacity());

    }

    public boolean storeData(int amount) {

        if (amount <= 0) {
            System.out.println("[Storage]Error : data size must be positive!!");
            return false;
        }
        if (amount > getAvailableCapacity()) {

            System.out.println("[Storage]Erorr : not enough space!!");
            return false;
        }
        this.usedCapacity += amount;
        System.out.println("Data has been Successfully Stored!!");
        return true;
    }

    public boolean removeData(int amount) {

        if (amount <= 0) {
            System.out.println("[Storage]Error : data size must be positive!!");
            return false;
        }
        if (amount > getAvailableCapacity()) {

            System.out.println("[Storage]Erorr : can not remove more than used Capacity!!");
            return false;
        }
        this.usedCapacity -= amount;
        System.out.println("Data has been Successfully Removed!!");
        return true;
    }

}
