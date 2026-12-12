/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class RAM {

    private int totalCapacity;
    private int usedMemory;
    private int availableMemory;

    
    public RAM(int totalCapacity, int usedMemory, int availableMemory) {
        if (totalCapacity <= 0) {
            this.totalCapacity = 64;
        } else {
            this.totalCapacity = totalCapacity;
        }
        this.usedMemory = 0;
        this.availableMemory = totalCapacity;
    }

    public int getAvailableMemory() {
        return availableMemory;
    }

    public void setAvailableMemory(int availableMemory) {
        this.availableMemory = availableMemory;
    }

    public RAM(int totalCapacity) {
        if (totalCapacity <= 0) {
            this.totalCapacity = 64;
        } else {
            this.totalCapacity = totalCapacity;
        }
        this.usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public void setUsedMemory(int usedMemory) {
        this.usedMemory = usedMemory;
    }

    public void displayMemoryInfo() {
        System.out.println("=======RAM Specifications=======");
        System.out.println("Total Capacity :" + totalCapacity + "MB");
        System.out.println("Total used Memory :" + usedMemory + "MB");
        System.out.println("Memory Availabe :" + getAvailableMemory() + "MB");
    }

    public boolean allocateMemory(int amount) {
        if (amount <= 0) {
            System.out.println("[RAM]Error : can not allocate negative or zero memory!!!");
            return false;
        }
        if (amount > getAvailableMemory()) {

            System.out.println("[RAM]Error :no enough memory");
            return false;
        }
        this.usedMemory += amount;
        return true;
    }

    public boolean releaseMemory(int amount) {
        if (amount > usedMemory) {
            System.out.println("memory used : " + usedMemory + "MB" + "can not release memory more than used!!");
            return false;
        }

        this.usedMemory -= amount;
        return true;

    }

}

