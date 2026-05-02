package com.mycompany.project;

public class Customer {
    private String name;
    private String address;
    private String mobileNumber;
    private double paidAmount;
    private double dueAmount;
    private String paymentDate;

    public Customer(String name, String address, String mobileNumber, double paidAmount, double dueAmount, String paymentDate) {
        this.name = name;
        this.address = address;
        this.mobileNumber = mobileNumber;
        this.paidAmount = paidAmount;
        this.dueAmount = dueAmount;
        this.paymentDate = paymentDate;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public double getPaidAmount() { return paidAmount; }
    public void setPaidAmount(double paidAmount) { this.paidAmount = paidAmount; }

    public double getDueAmount() { return dueAmount; }
    public void setDueAmount(double dueAmount) { this.dueAmount = dueAmount; }

    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Due Amount: " + dueAmount);
        System.out.println("Payment Date: " + paymentDate);
    }
}

