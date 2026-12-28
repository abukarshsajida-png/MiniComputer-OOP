/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class Program {
    
    private String name;
    private static int nextId = 1; // ✅ الإصلاح 1: تهيئة العداد ليبدأ من 1
    private int id;
    private ArrayList<Instruction> instructions;

    public Program(String name) {
        this.id = nextId++;
        this.name = name;
        this.instructions = new ArrayList<>();
    }
    
    public void addInstruction(Instruction newInstruction) {
        instructions.add(newInstruction);
    }
    
    public int getSize() {
        return instructions.size();
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
    
   
    public ArrayList<Instruction> getInstructions() {
        return instructions;
    }

    @Override
    public String toString() {
        
        return "Program [ID=" + id + ", Name=" + name + ", Size=" + getSize() + "]";
    }
}

