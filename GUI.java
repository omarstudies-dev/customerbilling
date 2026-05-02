package com.mycompany.project;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class GUI {
    private CustomerManager manager;
    private JFrame frame;
    private JTextArea outputArea;

    public GUI(CustomerManager manager) {
        this.manager = manager;
    }

    public void displayMainMenu() {
        frame = new JFrame("Customer Billing System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(6, 1));

        JButton btnAdd = new JButton("Add Customer");
        JButton btnEdit = new JButton("Edit Customer");
        JButton btnView = new JButton("View Customer");
        JButton btnList = new JButton("List Records");
        JButton btnSave = new JButton("Save Data");
        JButton btnLoad = new JButton("Load Data");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnView);
        buttonPanel.add(btnList);
        buttonPanel.add(btnSave);
        buttonPanel.add(btnLoad);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        frame.add(buttonPanel, BorderLayout.WEST);
        frame.add(scrollPane, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> getUserChoice(1));
        btnEdit.addActionListener(e -> getUserChoice(2));
        btnView.addActionListener(e -> getUserChoice(3));
        btnList.addActionListener(e -> displayRecordList());
        btnSave.addActionListener(e -> getUserChoice(5));
        btnLoad.addActionListener(e -> getUserChoice(6));

        frame.setVisible(true);
    }

    public void displayRecordList() {
        Vector<Customer> customers = manager.getCustomersList();
        if (customers.isEmpty()) {
            outputArea.setText("No records available.\n");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Customer c : customers) {
            sb.append("Name: ").append(c.getName()).append("\n");
            sb.append("Address: ").append(c.getAddress()).append("\n");
            sb.append("Mobile: ").append(c.getMobileNumber()).append("\n");
            sb.append("Paid Amount: ").append(c.getPaidAmount()).append("\n");
            sb.append("Due Amount: ").append(c.getDueAmount()).append("\n");
            sb.append("Payment Date: ").append(c.getPaymentDate()).append("\n");
            sb.append("---------------------------\n");
        }
        outputArea.setText(sb.toString());
    }

    public void getUserChoice(int choice) {
        switch (choice) {
            case 1:
                showAddCustomerDialog();
                break;
            case 2:
                showEditCustomerDialog();
                break;
            case 3:
                showViewCustomerDialog();
                break;
            case 5:
                manager.saveToFile();
                JOptionPane.showMessageDialog(frame, "Data saved successfully.");
                break;
            case 6:
                manager.loadFromFile();
                displayRecordList();
                JOptionPane.showMessageDialog(frame, "Data loaded successfully.");
                break;
        }
    }

    private void showAddCustomerDialog() {
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField mobileField = new JTextField();
        JTextField paidField = new JTextField();
        JTextField dueField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] message = {
            "Name:", nameField,
            "Address:", addressField,
            "Mobile Number:", mobileField,
            "Paid Amount:", paidField,
            "Due Amount:", dueField,
            "Payment Date:", dateField
        };

        int option = JOptionPane.showConfirmDialog(frame, message, "Add New Customer", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Customer c = new Customer(
                    nameField.getText(),
                    addressField.getText(),
                    mobileField.getText(),
                    Double.parseDouble(paidField.getText()),
                    Double.parseDouble(dueField.getText()),
                    dateField.getText()
                );
                manager.AddCustomer(c);
                outputArea.setText("Customer added successfully.\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please check numeric fields.");
            }
        }
    }

    private void showEditCustomerDialog() {
        String name = JOptionPane.showInputDialog(frame, "Enter the name of the customer to edit:");
        if (name != null && !name.trim().isEmpty()) {
            Customer c = manager.GetCustomerByName(name);
            if (c != null) {
                JTextField nameField = new JTextField(c.getName());
                JTextField addressField = new JTextField(c.getAddress());
                JTextField mobileField = new JTextField(c.getMobileNumber());
                JTextField paidField = new JTextField(String.valueOf(c.getPaidAmount()));
                JTextField dueField = new JTextField(String.valueOf(c.getDueAmount()));
                JTextField dateField = new JTextField(c.getPaymentDate());

                Object[] message = {
                    "Name:", nameField,
                    "Address:", addressField,
                    "Mobile Number:", mobileField,
                    "Paid Amount:", paidField,
                    "Due Amount:", dueField,
                    "Payment Date:", dateField
                };

                int option = JOptionPane.showConfirmDialog(frame, message, "Edit Customer", JOptionPane.OK_CANCEL_OPTION);
                if (option == JOptionPane.OK_OPTION) {
                    try {
                        Customer updatedC = new Customer(
                            nameField.getText(),
                            addressField.getText(),
                            mobileField.getText(),
                            Double.parseDouble(paidField.getText()),
                            Double.parseDouble(dueField.getText()),
                            dateField.getText()
                        );
                        manager.EditCustomer(name, updatedC);
                        outputArea.setText("Customer updated successfully.\n");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid input. Please check numeric fields.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Customer not found.");
            }
        }
    }

    private void showViewCustomerDialog() {
        String name = JOptionPane.showInputDialog(frame, "Enter the name of the customer to view:");
        if (name != null && !name.trim().isEmpty()) {
            Customer c = manager.GetCustomerByName(name);
            if (c != null) {
                String info = "Name: " + c.getName() + "\n" +
                              "Address: " + c.getAddress() + "\n" +
                              "Mobile: " + c.getMobileNumber() + "\n" +
                              "Paid: " + c.getPaidAmount() + "\n" +
                              "Due: " + c.getDueAmount() + "\n" +
                              "Date: " + c.getPaymentDate() + "\n";
                outputArea.setText(info);
            } else {
                outputArea.setText("Customer not found.\n");
            }
        }
    }
}
