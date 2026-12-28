/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.HashMap;

/**
 *
 * @author admin
 */
public class RAM {

    private int totalCapacity;
    private int usedMemory;

    private HashMap<Integer, Integer> memoryCells;

    public RAM(int totalCapacity) {
        if (totalCapacity <= 0) {
            this.totalCapacity = 64;
        } else {
            this.totalCapacity = totalCapacity;
        }
        this.usedMemory = 0;
        this.memoryCells = new HashMap<>();
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        }
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public void displayMemoryInfo() {
        System.out.println("=======RAM Specifications=======");
        System.out.println("Total Capacity :" + totalCapacity + "MB");
        System.out.println("Total used Memory :" + usedMemory + "MB");
        System.out.println("Memory Available :" + getAvailableMemory() + "MB");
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
        if (amount <= 0) {
            System.out.println("[RAM]Error : can not release negative or zero memory!!!");
            return false;
        }
        if (amount > usedMemory) {
            System.out.println("memory used : " + usedMemory + "MB can not release memory more than used!!");
            return false;
        }
        this.usedMemory -= amount;
        return true;
    }

    
    public void write(int address, int value) throws InvalidMemoryAddressException {
        if (address < 0 || address >= totalCapacity) {
            throw new InvalidMemoryAddressException(address, totalCapacity+"");
        }
        memoryCells.put(address, value);
    }

    public int read(int address) throws InvalidMemoryAddressException {
        if (address < 0 || address >= totalCapacity) {
            throw new InvalidMemoryAddressException(address, totalCapacity+"");
        }
        return memoryCells.getOrDefault(address, 0);
    }

    public void displayMemoryCells() {
        if (memoryCells.isEmpty()) {
            System.out.println("  RAM cells: empty");
            return;
        }
        System.out.println("  RAM cells (address -> value):");
        for (Integer addr : memoryCells.keySet()) {
            System.out.println("    [" + addr + "] = " + memoryCells.get(addr));
        }
    }
}
