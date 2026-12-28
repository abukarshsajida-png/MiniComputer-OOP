/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class InsufficientMemoryException extends ComputerException{
    
    
    private int requiredMemory;
    private int availableMemory;
    public InsufficientMemoryException(String message) {
        super(message);
    }

    public InsufficientMemoryException(int requiredMemory, int availableMemory, String message) {
        super("Insufficient memory !Required :"+requiredMemory+"Available :"+availableMemory+"KB");
        this.requiredMemory = requiredMemory;
        this.availableMemory = availableMemory;
    }

    public int getRequiredMemory() {
        return requiredMemory;
    }

    public void setRequiredMemory(int requiredMemory) {
        this.requiredMemory = requiredMemory;
    }

    public int getAvailableMemory() {
        return availableMemory;
    }

    public void setAvailableMemory(int availableMemory) {
        this.availableMemory = availableMemory;
    }
    
    
    
}
