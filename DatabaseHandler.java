package com.mycompany.project;

import java.io.*;
import java.util.Vector;

public class DatabaseHandler {
    private String filename;

    public DatabaseHandler(String filename) {
        this.filename = filename;
    }

    public void saveDataBase(Vector<Customer> customers) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Customer c : customers) {
                writer.println(c.getName() + "," + c.getAddress() + "," + c.getMobileNumber() + "," +
                               c.getPaidAmount() + "," + c.getDueAmount() + "," + c.getPaymentDate());
            }
        } catch (IOException e) {
            System.out.println("Error saving database: " + e.getMessage());
        }
    }

    public Vector<Customer> readDataBase() {
        Vector<Customer> customers = new Vector<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    Customer c = new Customer(parts[0], parts[1], parts[2],
                                              Double.parseDouble(parts[3]), Double.parseDouble(parts[4]), parts[5]);
                    customers.add(c);
                }
            }
        } catch (FileNotFoundException e) {
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading database: " + e.getMessage());
        }
        return customers;
    }

    public void updateDatabase(Vector<Customer> customers) {
        saveDataBase(customers);
    }
}

