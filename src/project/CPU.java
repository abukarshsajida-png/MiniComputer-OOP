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
public class CPU {
    private String model;
    private int numOfCores;
    private double clockSpeed;
    private int accumulator;      // ACC
    private int programmCounter;  // PC

    public CPU(String model, int numOfCores, double clockSpeed) {
        this.model = model;
        this.numOfCores = numOfCores;
        this.clockSpeed = clockSpeed;
        this.accumulator = 0;
        this.programmCounter = 0;
    }

    public String getModel() { return model; }
    public int getNumOfCores() { return numOfCores; }
    public double getClockSpeed() { return clockSpeed; }
    public int getAccumulator() { return accumulator; }
    public void setAccumulator(int accumulator) { this.accumulator = accumulator; }
    public int getProgrammCounter() { return programmCounter; }
    public void setProgrammCounter(int programmCounter) { this.programmCounter = programmCounter; }

    public void resetRegisters() {
        this.accumulator = 0;
        this.programmCounter = 0;
        System.out.println("CPU registers have been Reset");
    }

    public void displaySpecs() {
        System.out.println("=======CPU Specifications=======");
        System.out.println("Model : " + model);
        System.out.println("Number of Cores : " + numOfCores);
        System.out.println("Clock Speed = " + clockSpeed);
    }

    // =====================================================
    // Phase 3: Fetch - Decode - Execute Cycle
    // =====================================================
    public void runProgram(Program program, RAM ram)
            throws InvalidInstructionException, InvalidMemoryAddressException {

        ArrayList<Instruction> instructions = program.getInstructions();

        // تهيئة المسجلات قبل بدء التنفيذ
        this.accumulator = 0;
        this.programmCounter = 0;

        System.out.println("Starting CPU execution...");

        // 6. Repeat until HALT or error
        while (programmCounter < instructions.size()) {

            // 1. FETCH: جلب التعليمة باستخدام PC
            Instruction current = instructions.get(programmCounter);
            String opcode = current.getOpcode();
            int operand = current.getOperand();

            // 2. DECODE + 3. EXECUTE
            switch (opcode) {
                case "LOAD":
                    accumulator = operand;
                    System.out.println("  [LOAD ] ACC = " + accumulator);
                    break;

                case "ADD":
                    accumulator += operand;
                    System.out.println("  [ADD  ] ACC = " + accumulator);
                    break;

                case "SUB":
                    accumulator -= operand;
                    System.out.println("  [SUB  ] ACC = " + accumulator);
                    break;

                case "DIV":
                    if (operand == 0) {
                        throw new InvalidInstructionException(
                            "DIV by zero at PC=" + programmCounter);
                    }
                    accumulator /= operand;
                    System.out.println("  [DIV  ] ACC = " + accumulator);
                    break;

                case "STORE":
                    // 4. Update RAM: تعاون بين CPU و RAM
                    ram.write(operand, accumulator);
                    System.out.println("  [STORE] RAM[" + operand + "] = " + accumulator);
                    break;

                case "PRINT":
                    System.out.println("Output: " + accumulator);
                    break;

                case "HALT":
                    System.out.println("Program completed successfully.");
                    return; // إيقاف فوري

                default:
                    // 8. Detect invalid instructions
                    throw new InvalidInstructionException(
                        "Unsupported instruction: " + opcode + " at PC=" + programmCounter);
            }

            // 5. Advance PC
            programmCounter++;
        }

        System.out.println("Program completed successfully.");
    }
}