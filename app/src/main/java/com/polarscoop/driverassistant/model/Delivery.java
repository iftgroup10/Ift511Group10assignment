package com.polarscoop.driverassistant.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "deliveries")
public class Delivery {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String storeName;
    public String address;
    public String status; // Pending, Delivered, Failed
    public String failureReason;

    public Delivery(String storeName, String address, String status) {
        this.storeName = storeName;
        this.address = address;
        this.status = status;
    }
}
