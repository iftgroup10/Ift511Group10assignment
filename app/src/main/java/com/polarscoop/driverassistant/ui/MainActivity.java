package com.polarscoop.driverassistant.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.polarscoop.driverassistant.R;
import com.polarscoop.driverassistant.data.AppDatabase;
import com.polarscoop.driverassistant.model.Delivery;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private DeliveryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getDatabase(this);

        RecyclerView rvDeliveries = findViewById(R.id.rvDeliveries);
        rvDeliveries.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new DeliveryAdapter(delivery -> {
            Intent intent = new Intent(MainActivity.this, OrderDetailActivity.class);
            intent.putExtra("DELIVERY_ID", delivery.id);
            startActivity(intent);
        });
        rvDeliveries.setAdapter(adapter);

        db.deliveryDao().getAllDeliveries().observe(this, deliveries -> {
            adapter.setDeliveries(deliveries);
        });
    }
}
