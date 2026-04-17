package com.polarscoop.driverassistant.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.polarscoop.driverassistant.model.Delivery;
import com.polarscoop.driverassistant.model.OrderItem;

import java.util.List;

@Dao
public interface DeliveryDao {
    @Insert
    long insertDelivery(Delivery delivery);

    @Insert
    void insertOrderItem(OrderItem orderItem);

    @Query("SELECT * FROM deliveries")
    LiveData<List<Delivery>> getAllDeliveries();

    @Query("SELECT COUNT(*) FROM deliveries")
    int getDeliveryCount();

    @Query("SELECT * FROM deliveries WHERE id = :deliveryId")
    LiveData<Delivery> getDeliveryById(int deliveryId);

    @Query("SELECT * FROM order_items WHERE deliveryId = :deliveryId")
    LiveData<List<OrderItem>> getOrderItemsForDelivery(int deliveryId);

    @Update
    void updateDelivery(Delivery delivery);
}
