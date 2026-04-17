package com.polarscoop.driverassistant.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "order_items")
public class OrderItem {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public int deliveryId;
    public String itemName;
    public int quantity;

    public OrderItem(int deliveryId, String itemName, int quantity) {
        this.deliveryId = deliveryId;
        this.itemName = itemName;
        this.quantity = quantity;
    }
}
