/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class InvalidInstructionException extends ComputerException{
    
    private String invalidOpcode;
    private int instructionIndex;
    
    public InvalidInstructionException(String message) {
        super(message);
    }

    public InvalidInstructionException(String Opcode, int Index) {
        super("Invalid Instruction "+Opcode+"at Position "+Index);
        this.invalidOpcode = Opcode;
        this.instructionIndex = Index;
    }
    
    

    public String getInvalidOpcode() {
        return invalidOpcode;
    }

    public int getInstructionIndex() {
        return instructionIndex;
    }
    
    
}
