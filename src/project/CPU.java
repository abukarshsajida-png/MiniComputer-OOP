/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author admin
 */
public class CPU {
    private String model;
    private int numOfCores;
    private double clockSpeed;
    private int accumulator;
    private int programmCounter;

    public CPU(String model, int numOfCores, double clockSpeed, int accumulator, int programmCounter) {
        this.model = model;
        this.numOfCores = numOfCores;
        this.clockSpeed = clockSpeed;
        this.accumulator = accumulator;
        this.programmCounter = programmCounter;
    }

    
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getNumOfCores() {
        return numOfCores;
    }

    public void setNumOfCores(int numOfCores) {
        this.numOfCores = numOfCores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public void setClockSpeed(double clockSpeed) {
        this.clockSpeed = clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public int getProgrammCounter() {
        return programmCounter;
    }

    public void setProgrammCounter(int programmCounter) {
        this.programmCounter = programmCounter;
    }
    
    public void resetRegisters(){
    
        this.accumulator=0;
        this.programmCounter=0;
        System.out.println("CPU registers have been Reset");
    }
    public void displaySpecs(){
    
        System.out.println("=======CPU Specifications=======");
        System.out.println("Model : "+model);
        System.out.println("Number of Cores : "+numOfCores);
        System.out.println("Clock Speed = "+clockSpeed);
    }
    
}
