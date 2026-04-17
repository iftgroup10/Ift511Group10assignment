package com.polarscoop.driverassistant.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.polarscoop.driverassistant.R;
import com.polarscoop.driverassistant.data.AppDatabase;
import com.polarscoop.driverassistant.model.Delivery;

public class OrderDetailActivity extends AppCompatActivity {

    private AppDatabase db;
    private OrderItemAdapter adapter;
    private Delivery currentDelivery;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_detail);

        int deliveryId = getIntent().getIntExtra("DELIVERY_ID", -1);
        if (deliveryId == -1) {
            finish();
            return;
        }

        db = AppDatabase.getDatabase(this);

        TextView tvStoreName = findViewById(R.id.tvStoreNameDetail);
        TextView tvAddress = findViewById(R.id.tvAddressDetail);
        RecyclerView rvOrderItems = findViewById(R.id.rvOrderItems);
        Button btnMarkDelivered = findViewById(R.id.btnMarkDelivered);
        Button btnMarkFailed = findViewById(R.id.btnMarkFailed);

        rvOrderItems.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrderItemAdapter();
        rvOrderItems.setAdapter(adapter);

        db.deliveryDao().getDeliveryById(deliveryId).observe(this, delivery -> {
            if (delivery != null) {
                currentDelivery = delivery;
                tvStoreName.setText(delivery.storeName);
                tvAddress.setText(delivery.address);

                // Disable buttons if already processed
                if (!"Pending".equals(delivery.status)) {
                    btnMarkDelivered.setEnabled(false);
                    btnMarkFailed.setEnabled(false);
                    btnMarkDelivered.setAlpha(0.5f);
                    btnMarkFailed.setAlpha(0.5f);
                }
            }
        });

        db.deliveryDao().getOrderItemsForDelivery(deliveryId).observe(this, items -> {
            if (items != null) {
                adapter.setOrderItems(items);
            }
        });

        btnMarkDelivered.setOnClickListener(v -> updateStatus("Delivered", null));
        btnMarkFailed.setOnClickListener(v -> showFailureDialog());
    }

    private void showFailureDialog() {
        EditText etReason = new EditText(this);
        etReason.setHint("e.g. Store Closed");

        new AlertDialog.Builder(this)
                .setTitle("Mark as Failed")
                .setMessage("Enter a reason for delivery failure:")
                .setView(etReason)
                .setPositiveButton("Submit", (dialog, which) -> {
                    String reason = etReason.getText().toString();
                    updateStatus("Failed", reason);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void updateStatus(String status, String reason) {
        if (currentDelivery != null) {
            currentDelivery.status = status;
            currentDelivery.failureReason = reason;
            AppDatabase.databaseWriteExecutor.execute(() -> {
                db.deliveryDao().updateDelivery(currentDelivery);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Status updated to " + status, Toast.LENGTH_SHORT).show();
                    finish();
                });
            });
        }
    }
}
