/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class ComputerPoweredOffException extends ComputerException{
    
    public ComputerPoweredOffException(String message) {
        super(message);
    }
    
    public ComputerPoweredOffException()
    {super("Computer is powred off ! PLEASE turn it on .");}
    
    
}
