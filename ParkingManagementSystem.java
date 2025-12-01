/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parkingmanagementsystem;

/**
 *
 * @author Jo
 */
import javax.swing.*;
import java.time.*;
import java.util.*;

public class ParkingManagementSystem {

    private static final int PARKING_SPOTS = 10;
    private static List<Vehicle> vehicles = new ArrayList<>();
    private static int availableSpots = PARKING_SPOTS;

    static class Vehicle {
        String regNumber;
        String vehicleType;
        LocalDateTime parkTime;
        int spotNumber;

        Vehicle(String regNumber, String vehicleType, LocalDateTime parkTime, int spotNumber) {
            this.regNumber = regNumber;
            this.vehicleType = vehicleType;
            this.parkTime = parkTime;
            this.spotNumber = spotNumber;
        }
    }

    private static int getFeeByVehicleType(String vehicleType, double duration) {
        int feePerHour;

        switch (vehicleType) {
            case "Truck" -> feePerHour = 35;
            case "Bike" -> feePerHour = 20;
            case "Bus" -> feePerHour = 50;
            case "Auto" -> feePerHour = 35;
            default -> feePerHour = 0;
        }

        int fee = (int) (duration * feePerHour);
        return duration < 1 ? feePerHour : fee;
    }

    private static void parkVehicle() {
        if (availableSpots <= 0) {
            JOptionPane.showMessageDialog(null, "Parking is full! No spots available.");
            return;
        }

        JTextField regInput = new JTextField();
Object[] regMessage = {"Enter vehicle registration number:", regInput};
Object[] regOptions = {"Proceed", "Cancel"};
int regOption = JOptionPane.showOptionDialog(null, regMessage, "Input",
        JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
        null, regOptions, regOptions[0]);

if (regOption != 0 || regInput.getText().trim().isEmpty()) return;
String regNumber = regInput.getText().trim();

        
        if (regNumber == null || regNumber.trim().isEmpty()) return;

        for (Vehicle v : vehicles) {
            if (v.regNumber.equalsIgnoreCase(regNumber.trim())) {
                JOptionPane.showMessageDialog(null, "Vehicle with registration " + regNumber + " is already parked.");
                return;
            }
        }

        String[] types = {"Truck", "Bike", "Bus", "Auto"};
JComboBox<String> typeBox = new JComboBox<>(types);
Object[] typeMessage = {"Select vehicle type:", typeBox};
Object[] typeOptions = {"Proceed", "Cancel"};
int typeOption = JOptionPane.showOptionDialog(null, typeMessage, "Vehicle Type",
        JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
        null, typeOptions, typeOptions[0]);

if (typeOption != 0) return;
String vehicleType = (String) typeBox.getSelectedItem();


        LocalDateTime currentTime = LocalDateTime.now();
        int spotNumber = PARKING_SPOTS - availableSpots + 1;

        Vehicle newVehicle = new Vehicle(regNumber.trim(), vehicleType, currentTime, spotNumber);
        vehicles.add(newVehicle);
        availableSpots--;
        String spot = null;

        int option = JOptionPane.showOptionDialog(
    null,
    "Vehicle parked successfully at spot " + spot + ".",
    "Message",
    JOptionPane.DEFAULT_OPTION,
    JOptionPane.INFORMATION_MESSAGE,
    null,
    new String[]{"Home"},
    "Home"
);
if (option == 0) {
    main(null); // Go back to main menu
    return;
}

    }

    private static void unparkVehicle() {
        JTextField regInput = new JTextField();
Object[] unparkMessage = {"Enter vehicle registration number to unpark:", regInput};
Object[] unparkOptions = {"Proceed", "Cancel"};
int unparkOption = JOptionPane.showOptionDialog(null, unparkMessage, "Unpark Vehicle",
        JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
        null, unparkOptions, unparkOptions[0]);

if (unparkOption != 0 || regInput.getText().trim().isEmpty()) return;
String regNumber = regInput.getText().trim();

        
        if (regNumber == null || regNumber.trim().isEmpty()) return;

        for (Iterator<Vehicle> iterator = vehicles.iterator(); iterator.hasNext(); ) {
            Vehicle v = iterator.next();
            if (v.regNumber.equalsIgnoreCase(regNumber.trim())) {
                LocalDateTime currentTime = LocalDateTime.now();
                double duration = Duration.between(v.parkTime, currentTime).toMinutes() / 60.0;

                int fee = getFeeByVehicleType(v.vehicleType, duration);

                String message = "Vehicle with registration " + regNumber + " unparked from spot " + v.spotNumber +
                        ".\nTotal parking duration: " + String.format("%.2f", duration) + " hours.\nFee: ₹" + fee;
                int option = JOptionPane.showOptionDialog(
    null,
    message,
    "Message",
    JOptionPane.DEFAULT_OPTION,
    JOptionPane.INFORMATION_MESSAGE,
    null,
    new String[]{"Home"},
    "Home"
);
if (option == 0) {
    main(null); // Go back to main menu
    return;
}


                iterator.remove();
                availableSpots++;
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Vehicle with registration " + regNumber + " not found.");
    }

    private static void displayVehicles() {
        if (vehicles.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No vehicles are currently parked.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Currently Parked Vehicles:\n\n");
        for (Vehicle v : vehicles) {
            sb.append("Spot ").append(v.spotNumber)
              .append(": ").append(v.regNumber)
              .append(" - ").append(v.vehicleType)
              .append(" - Parked at ").append(v.parkTime)
              .append("\n");
        }

        sb.append("\nTotal spots: ").append(PARKING_SPOTS)
          .append("\nAvailable spots: ").append(availableSpots);

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public static void main(String[] args) {
        while (true) {
            String[] options = {"Park Vehicle", "Unpark Vehicle", "Display Parked Vehicles", "Exit"};
            int choice = JOptionPane.showOptionDialog(null,
                    "Welcome to the Parking Management System",
                    "Parking System",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]);

            switch (choice) {
                case 0 -> parkVehicle();
                case 1 -> unparkVehicle();
                case 2 -> displayVehicles();
                case 3, JOptionPane.CLOSED_OPTION -> {
                    JOptionPane.showMessageDialog(null, "Exiting system.");
                    System.exit(0);
                }
            }
        }
    }
}
