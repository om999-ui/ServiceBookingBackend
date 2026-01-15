package com.servicebooking.model;

public class Booking {
    private int id;
    private String customerName;
    private String serviceType;
    private String status;

    public Booking(int id, String customerName, String serviceType, String status) {
        this.id = id;
        this.customerName = customerName;
        this.serviceType = serviceType;
        this.status = status;
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getServiceType() { return serviceType; }
    public String getStatus() { return status; }
}
