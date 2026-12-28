/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class InvalidMemoryAddressException extends ComputerException{
    private int invalidAddress;
    
    public InvalidMemoryAddressException(String message) {
        super(message);
    }

    public InvalidMemoryAddressException(int invalidAddress, String message) {
        super("Invalid Memory Address :"+invalidAddress);
        this.invalidAddress = invalidAddress;
    }

    public int getInvalidAddress() {
        return invalidAddress;
    }

    
    
    
    
}
