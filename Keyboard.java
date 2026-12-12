/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author hmyda
 */
public class Keyboard implements Connectable{
    private String keyboardType;
    private boolean connected;

    public Keyboard(String keyboardType) {
        this.keyboardType = keyboardType;
        this.connected = false;
    }

    @Override
    public void connect() {
        connected = true;
        System.out.println(keyboardType + " keyboard connected successfully.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println(keyboardType + " keyboard disconnected successfully.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Keyboard Type: " + keyboardType);
        System.out.println("Connection Status: " + (connected ? "Connected" : "Disconnected"));
    }

}
