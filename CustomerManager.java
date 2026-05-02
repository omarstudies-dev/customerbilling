package com.mycompany.project;

import java.util.Vector;

public class CustomerManager {
    private Vector<Customer> Customers;
    private String Filename;

    private DatabaseHandler dbHandler;

    public CustomerManager(String filename) {
        this.Filename = filename;
        this.Customers = new Vector<>();
        this.dbHandler = new DatabaseHandler(this.Filename);
    }

    public void AddCustomer(Customer customer) {
        Customers.add(customer);
    }

    public void EditCustomer(String name, Customer updatedCustomer) {
        for (int i = 0; i < Customers.size(); i++) {
            if (Customers.get(i).getName().equalsIgnoreCase(name)) {
                Customers.set(i, updatedCustomer);
                break;
            }
        }
    }

    public Customer GetCustomerByName(String name) {
        for (Customer c : Customers) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public Vector<Customer> getCustomersList() {
        return Customers;
    }

    public void saveToFile() {
        dbHandler.saveDataBase(Customers);
    }

    public void loadFromFile() {
        this.Customers = dbHandler.readDataBase();
    }
}
