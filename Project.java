package com.mycompany.project;

public class Project {

    public static void main(String[] args) {
        System.out.println("Starting Customer Billing System GUI...");
        CustomerManager manager = new CustomerManager("customers_db.txt");
        GUI gui = new GUI(manager);
        gui.displayMainMenu();
    }
}
