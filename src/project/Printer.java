/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author hmyda
 */
public class Printer implements Connectable{
     private String printerName;
    private boolean connected;

    public Printer(String printerName) {
        this.printerName = printerName;
        this.connected = false;
    }

    @Override
    public void connect() {
        connected = true;
        System.out.println(printerName + " connected successfully.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println(printerName + " disconnected successfully.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Printer Name: " + printerName);
        System.out.println("Connection Status: " + (connected ? "Connected" : "Disconnected"));
    }
}
