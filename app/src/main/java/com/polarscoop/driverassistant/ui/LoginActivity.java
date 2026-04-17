package com.polarscoop.driverassistant.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.polarscoop.driverassistant.R;
import com.polarscoop.driverassistant.data.AppDatabase;
import com.polarscoop.driverassistant.data.DeliveryDao;
import com.polarscoop.driverassistant.model.Delivery;
import com.polarscoop.driverassistant.model.OrderItem;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        TextInputEditText etDriverId = findViewById(R.id.etDriverId);
        TextInputEditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String driverId = etDriverId.getText().toString();
            String password = etPassword.getText().toString();

            if ("driver".equals(driverId) && "password".equals(password)) {
                seedDatabaseAndNavigate();
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void seedDatabaseAndNavigate() {
        AppDatabase db = AppDatabase.getDatabase(this);
        AppDatabase.databaseWriteExecutor.execute(() -> {
            DeliveryDao dao = db.deliveryDao();
            if (dao.getDeliveryCount() == 0) {
                // Seed mock data
                long id1 = dao.insertDelivery(new Delivery("Sandy's Cafe", "123 Ocean Blvd, Beach City", "Pending"));
                dao.insertOrderItem(new OrderItem((int)id1, "Vanilla Bean Tubs", 5));
                dao.insertOrderItem(new OrderItem((int)id1, "Chocolate Fudge Tubs", 2));

                long id2 = dao.insertDelivery(new Delivery("The Scoop Shop", "456 Main St, Downtown", "Pending"));
                dao.insertOrderItem(new OrderItem((int)id2, "Strawberry Swirl Tubs", 3));
                dao.insertOrderItem(new OrderItem((int)id2, "Mint Chip Tubs", 4));

                long id3 = dao.insertDelivery(new Delivery("Gourmet Grocers", "789 Pine Rd, Suburbia", "Pending"));
                dao.insertOrderItem(new OrderItem((int)id3, "Caramel Pecan Tubs", 6));
                dao.insertOrderItem(new OrderItem((int)id3, "Rocky Road Tubs", 3));

                long id4 = dao.insertDelivery(new Delivery("Cafe Delight", "101 Elm St, Old Town", "Pending"));
                dao.insertOrderItem(new OrderItem((int)id4, "Vanilla Bean Tubs", 2));
                dao.insertOrderItem(new OrderItem((int)id4, "Mango Sorbet Tubs", 5));

                long id5 = dao.insertDelivery(new Delivery("Corner Store", "202 Maple Ave, Heights", "Pending"));
                dao.insertOrderItem(new OrderItem((int)id5, "Chocolate Fudge Tubs", 8));
                dao.insertOrderItem(new OrderItem((int)id5, "Coffee Toffee Tubs", 2));
            }

            runOnUiThread(() -> {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            });
        });
    }
}
