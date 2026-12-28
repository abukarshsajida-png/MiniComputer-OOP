/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class Instruction {
    private String opcode;
    private int operand;

    public Instruction(String opcode, int operand) {
        this.opcode = opcode.toUpperCase();
        this.operand = operand;
    }

    public String getOpcode() {
        return opcode;
    }

    public int getOperand() {
        return operand;
    }

    @Override
    public String toString() {
        return opcode +" "+operand; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
